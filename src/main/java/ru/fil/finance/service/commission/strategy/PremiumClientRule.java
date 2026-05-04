package ru.fil.finance.service.commission.strategy;

import org.springframework.stereotype.Component;
import ru.fil.finance.model.enums.ClientType;
import ru.fil.finance.model.utils.CommissionCalculation;

import java.math.BigDecimal;

@Component
public class PremiumClientRule implements CommissionCalculationRule {

    private static final BigDecimal PREMIUM_COMMISSION_DISCOUNT = BigDecimal.valueOf(0.5);  // скидка с комиссии для премиум-клиента

    @Override
    public void applyRule(CommissionCalculation commissionCalculation) {
        ClientType clientType = commissionCalculation.getTranCreateCommand().clientType();
        if (clientType == ClientType.PREMIUM) {
            BigDecimal currCommission = commissionCalculation.getCommission();
            BigDecimal commissionWithDiscount = currCommission.multiply(PREMIUM_COMMISSION_DISCOUNT);
            commissionCalculation.setCommission(commissionWithDiscount);
        }
    }

    @Override
    public int getOrder() {
        return 100;
    }
}
