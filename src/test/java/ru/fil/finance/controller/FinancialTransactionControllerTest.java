package ru.fil.finance.controller;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.fil.finance.model.entity.FinancialTransaction;
import ru.fil.finance.model.enums.ClientType;
import ru.fil.finance.model.enums.OperationType;
import ru.fil.finance.repository.FinancialTransactionRepository;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Testcontainers
@Transactional
public class FinancialTransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FinancialTransactionRepository repository;

    @Container
    @ServiceConnection  // вместо @DynamicPropertySource
    private static final PostgreSQLContainer pg = new PostgreSQLContainer<>("postgres:17");

    @Test
    void createFinancialTransaction_shouldCreateAndSaveCorrectly() throws Exception {
        long beforeSave = repository.count();

        String requestJSON = """
                {
                    "clientType": "STANDARD",
                    "operationType": "TRANSFER",
                    "amount": 10000.00,
                    "isInternational": false
                }
                """;

        mockMvc.perform(post("/transactions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJSON)
        ).andExpect(status().isOk())
                .andExpect(jsonPath("$.commission").value(100.00))
                .andExpect(jsonPath("$.totalAmount").value(10100.00));

        long afterSave = repository.count();
        assertEquals(beforeSave + 1, afterSave);
    }

    @Test
    void getFinancialTransactionById_shouldReturnCreatedTransaction() throws Exception {
        FinancialTransaction transaction = new FinancialTransaction();
        transaction.setClientType(ClientType.STANDARD);
        transaction.setOperationType(OperationType.TRANSFER);
        transaction.setAmount(BigDecimal.valueOf(10000.00));
        transaction.setIsInternational(false);
        transaction.setCommission(BigDecimal.valueOf(100.00));
        transaction.setTotalAmount(BigDecimal.valueOf(10100.00));
        transaction.setCompletedAt(OffsetDateTime.now());
        FinancialTransaction savedTransaction = repository.save(transaction);

        long id = savedTransaction.getId();
        mockMvc.perform(get("/transactions/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.commission").value(100.00))
                .andExpect(jsonPath("$.totalAmount").value(10100.00));
    }
}
