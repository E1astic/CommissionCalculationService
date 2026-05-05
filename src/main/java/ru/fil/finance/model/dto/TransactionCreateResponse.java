package ru.fil.finance.model.dto;

import java.math.BigDecimal;

public record TransactionCreateResponse(
        Long id,
        BigDecimal commission,
        BigDecimal totalAmount
) {
}
