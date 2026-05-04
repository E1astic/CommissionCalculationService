package ru.fil.finance.service.commission.strategy;

import org.springframework.stereotype.Component;
import ru.fil.finance.model.utils.CommissionCalculation;

import java.math.BigDecimal;

@Component
public class InternationalRule implements CommissionCalculationRule {

    private static final BigDecimal INTERNATIONAL_COMMISSION = BigDecimal.valueOf(0.01);    // международная операция

    @Override
    public void applyRule(CommissionCalculation commissionCalculation) {
        BigDecimal amount = commissionCalculation.getTranCreateCommand().amount();
        Boolean isInternational = commissionCalculation.getTranCreateCommand().isInternational();

        if (isInternational) {
            BigDecimal calcCommission = amount.multiply(INTERNATIONAL_COMMISSION);
            BigDecimal currCommission = commissionCalculation.getCommission();
            commissionCalculation.setCommission(currCommission.add(calcCommission));
        }
    }
}
