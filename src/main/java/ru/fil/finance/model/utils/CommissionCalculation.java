package ru.fil.finance.model.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import ru.fil.finance.model.dto.TransactionCreateCommand;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class CommissionCalculation {

    private TransactionCreateCommand tranCreateCommand;
    private BigDecimal commission;
}
