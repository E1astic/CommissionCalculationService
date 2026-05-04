package ru.fil.finance.service.commission.strategy;

import org.springframework.stereotype.Component;
import ru.fil.finance.model.enums.OperationType;
import ru.fil.finance.model.utils.CommissionCalculation;

import java.math.BigDecimal;

@Component
public class OperationTypeRule implements CommissionCalculationRule {

    private static final BigDecimal TRANSFER_COMMISSION = BigDecimal.valueOf(0.01);     // перевод
    private static final BigDecimal WITHDRAWAL_COMMISSION = BigDecimal.valueOf(0.015);  // снятие
    private static final BigDecimal TOP_UP_COMMISSION = BigDecimal.valueOf(0.0);        // пополнение

    @Override
    public void applyRule(CommissionCalculation commissionCalculation) {
        BigDecimal amount = commissionCalculation.getTranCreateCommand().amount();
        OperationType operationType = commissionCalculation.getTranCreateCommand().operationType();

        BigDecimal calcCommission = switch (operationType) {
            case TRANSFER -> amount.multiply(TRANSFER_COMMISSION);
            case WITHDRAWAL -> amount.multiply(WITHDRAWAL_COMMISSION);
            case TOP_UP -> amount.multiply(TOP_UP_COMMISSION);
        };

        BigDecimal currCommission = commissionCalculation.getCommission();
        commissionCalculation.setCommission(currCommission.add(calcCommission));
    }
}
