package ru.fil.finance.service.commission.strategy;

import ru.fil.finance.model.utils.CommissionCalculation;

public interface CommissionCalculationRule {

    void applyRule(CommissionCalculation commissionCalculation);

    default int getOrder() {
        return 0;
    }
}
