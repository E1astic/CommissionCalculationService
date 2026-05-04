package ru.fil.finance.service.commission;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.fil.finance.model.dto.TransactionCreateCommand;
import ru.fil.finance.model.utils.CommissionCalculation;
import ru.fil.finance.service.commission.strategy.CommissionCalculationRule;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommissionService {

    private final List<CommissionCalculationRule> commissionRules;

    @PostConstruct
    public void sortCommissionRules() {
        commissionRules.sort(Comparator.comparingInt(CommissionCalculationRule::getOrder));
    }

    public BigDecimal calculateCommission(TransactionCreateCommand transaction) {
        CommissionCalculation commissionCalculation = new CommissionCalculation(transaction, BigDecimal.ZERO);
        for (CommissionCalculationRule rule : commissionRules) {
            rule.applyRule(commissionCalculation);
        }
        return commissionCalculation.getCommission().setScale(2, RoundingMode.DOWN);
    }
}
