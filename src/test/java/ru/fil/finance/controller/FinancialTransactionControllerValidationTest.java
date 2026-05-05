package ru.fil.finance.controller;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.fil.finance.converter.FinancialTransactionConverter;
import ru.fil.finance.service.FinancialTransactionService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FinancialTransactionController.class)
public class FinancialTransactionControllerValidationTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean private FinancialTransactionConverter converter;
    @MockitoBean private FinancialTransactionService service;

    @ParameterizedTest
    @ValueSource(doubles = {-0.01, 0.00})
    void createFinancialTransaction_shouldThrowAmountValidationException(double amount) throws Exception {
        String requestJSON = """
                {
                    "clientType": "STANDARD",
                    "operationType": "TRANSFER",
                    "amount": %s,
                    "isInternational": false
                }
                """.formatted(amount);

        mockMvc.perform(post("/transactions")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJSON)
        ).andExpect(status().isBadRequest());

        verify(converter, never()).mapToTransactionCreateCommand(any());
        verify(service, never()).processTransaction(any());
    }
}
