package ru.fil.finance.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.fil.finance.converter.FinanceTransactionConverter;
import ru.fil.finance.exception.LargeAmountException;
import ru.fil.finance.model.dto.TransactionCreateCommand;
import ru.fil.finance.model.enums.ClientType;
import ru.fil.finance.model.enums.OperationType;
import ru.fil.finance.repository.FinanceTransactionRepository;
import ru.fil.finance.service.commission.CommissionService;

import java.math.BigDecimal;

@ExtendWith(MockitoExtension.class)
public class FinancialTransactionServiceTest {

    @Mock private FinanceTransactionRepository tranRepository;
    @Mock private CommissionService commissionService;
    @Mock private FinanceTransactionConverter tranConverter;

    @InjectMocks
    private FinanceTransactionService financeTransactionService;

    @Test
    void processTransaction_shouldThrowException() {
        TransactionCreateCommand command = new TransactionCreateCommand(ClientType.STANDARD, OperationType.TRANSFER, BigDecimal.valueOf(200_000.01), false);
        Assertions.assertThrows(LargeAmountException.class, () -> financeTransactionService.processTransaction(command));
    }
}
