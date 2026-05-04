package ru.fil.finance.service.commission.strategy;

import org.springframework.stereotype.Component;
import ru.fil.finance.model.utils.CommissionCalculation;

import java.math.BigDecimal;

@Component
public class LimitsRule implements CommissionCalculationRule{

    private static final BigDecimal MIN_COMMISSION = BigDecimal.valueOf(30.0);
    private static final BigDecimal MAX_COMMISSION = BigDecimal.valueOf(1000.0);

    @Override
    public void applyRule(CommissionCalculation commissionCalculation) {
        BigDecimal currCommission = commissionCalculation.getCommission();
        if (currCommission.compareTo(MIN_COMMISSION) < 0) {
            commissionCalculation.setCommission(MIN_COMMISSION);
        }
        if (currCommission.compareTo(MAX_COMMISSION) > 0) {
            commissionCalculation.setCommission(MAX_COMMISSION);
        }
    }

    @Override
    public int getOrder() {
        return 200;
    }
}
