package ru.fil.finance.model.dto;

import ru.fil.finance.model.enums.ClientType;
import ru.fil.finance.model.enums.OperationType;

import java.math.BigDecimal;

public record TransactionCreateCommand(
        ClientType clientType,
        OperationType operationType,
        BigDecimal amount,
        Boolean isInternational
) {
}
