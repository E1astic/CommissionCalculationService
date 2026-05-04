package ru.fil.finance.converter;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.fil.finance.model.dto.TransactionCreateRequest;

import java.math.BigDecimal;

@ExtendWith(MockitoExtension.class)
public class FinancialTransactionConverterTest {

    @Test
    void mapToTransactionCreateCommand_shouldThrowZeroAmountException() {
        TransactionCreateRequest request = new TransactionCreateRequest(null, "transfer", BigDecimal.ZERO, false);
        FinanceTransactionConverter converter = new FinanceTransactionConverter();

        Assertions.assertThrows(IllegalArgumentException.class, () -> converter.mapToTransactionCreateCommand(request));
    }

    @Test
    void mapToTransactionCreateCommand_shouldThrowNegativeAmountException() {
        TransactionCreateRequest request = new TransactionCreateRequest(null, "transfer", BigDecimal.valueOf(-1.0), false);
        FinanceTransactionConverter converter = new FinanceTransactionConverter();

        Assertions.assertThrows(IllegalArgumentException.class, () -> converter.mapToTransactionCreateCommand(request));
    }
}
