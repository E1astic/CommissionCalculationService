package ru.fil.finance.model.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

public record TransactionCreateRequest(

        String clientType,

        @NotBlank(message = "Operation type should not be blank")
        String operationType,

        @DecimalMin(value = "0.01", message = "Amount should be greater or equal to 0.01")
        BigDecimal amount,

        Boolean isInternational
) {
}
