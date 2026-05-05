package ru.fil.finance.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.fil.finance.converter.FinancialTransactionConverter;
import ru.fil.finance.exception.LargeAmountException;
import ru.fil.finance.model.dto.TransactionCreateCommand;
import ru.fil.finance.model.enums.ClientType;
import ru.fil.finance.model.enums.OperationType;
import ru.fil.finance.repository.FinancialTransactionRepository;
import ru.fil.finance.service.commission.CommissionService;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class FinancialTransactionServiceTest {

    @Mock private FinancialTransactionRepository tranRepository;
    @Mock private CommissionService commissionService;
    @Mock private FinancialTransactionConverter tranConverter;

    @InjectMocks
    private FinancialTransactionService financeTransactionService;

    @Test
    void processTransaction_shouldThrowLargeAmountException() {
        TransactionCreateCommand command = new TransactionCreateCommand(ClientType.STANDARD, OperationType.TRANSFER, BigDecimal.valueOf(200_000.01), false);

        Assertions.assertThrows(LargeAmountException.class, () -> financeTransactionService.processTransaction(command));
        verify(commissionService, never()).calculateCommission(any());
        verify(tranConverter, never()).mapToFinancialTransaction(any(), any(), any());
        verify(tranRepository, never()).save(any());
    }

    @Test
    void processTransaction_shouldThrowIllegalArgumentException() {
        TransactionCreateCommand command = new TransactionCreateCommand(ClientType.STANDARD, OperationType.TRANSFER, BigDecimal.ZERO, false);

        Assertions.assertThrows(IllegalArgumentException.class, () -> financeTransactionService.processTransaction(command));
        verify(commissionService, never()).calculateCommission(any());
        verify(tranConverter, never()).mapToFinancialTransaction(any(), any(), any());
        verify(tranRepository, never()).save(any());
    }
}
