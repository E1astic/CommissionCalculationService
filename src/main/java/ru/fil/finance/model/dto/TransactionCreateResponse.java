package ru.fil.finance.model.dto;

import java.math.BigDecimal;

public record TransactionCreateResponse(
        BigDecimal commission,
        BigDecimal totalAmount
) {
}
