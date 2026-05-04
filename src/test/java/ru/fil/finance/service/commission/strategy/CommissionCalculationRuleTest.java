package ru.fil.finance.service.commission.strategy;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.fil.finance.model.dto.TransactionCreateCommand;
import ru.fil.finance.model.enums.ClientType;
import ru.fil.finance.model.utils.CommissionCalculation;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CommissionCalculationRuleTest {

    @Test
    void shouldCalculateStandardClientCommission() {
        TransactionCreateCommand tranCreateCommand = new TransactionCreateCommand(
                ClientType.STANDARD, null, null, false);
        CommissionCalculation commissionCalculation = new CommissionCalculation(tranCreateCommand, BigDecimal.valueOf(100.0));

        CommissionCalculationRule premiumClientRule = new PremiumClientRule();
        premiumClientRule.applyRule(commissionCalculation);

        BigDecimal expectedCommission = BigDecimal.valueOf(100.0);
        BigDecimal actualCommission = commissionCalculation.getCommission().setScale(1, RoundingMode.DOWN);
        Assertions.assertEquals(expectedCommission, actualCommission);
    }

    @Test
    void shouldCalculatePremiumClientCommission() {
        TransactionCreateCommand tranCreateCommand = new TransactionCreateCommand(
                ClientType.PREMIUM, null, null, false);
        CommissionCalculation commissionCalculation = new CommissionCalculation(tranCreateCommand, BigDecimal.valueOf(100.0));

        CommissionCalculationRule premiumClientRule = new PremiumClientRule();
        premiumClientRule.applyRule(commissionCalculation);

        BigDecimal expectedCommission = BigDecimal.valueOf(50.0);
        BigDecimal actualCommission = commissionCalculation.getCommission().setScale(1, RoundingMode.DOWN);
        Assertions.assertEquals(expectedCommission, actualCommission);
    }

    @Test
    void shouldCalculateInternationalCommission() {
        TransactionCreateCommand tranCreateCommand = new TransactionCreateCommand(
                null, null, BigDecimal.valueOf(10_000.0), true);
        CommissionCalculation commissionCalculation = new CommissionCalculation(tranCreateCommand, BigDecimal.ZERO);

        CommissionCalculationRule internationalRule = new InternationalRule();
        internationalRule.applyRule(commissionCalculation);

        BigDecimal expectedCommission = BigDecimal.valueOf(100.0);
        BigDecimal actualCommission = commissionCalculation.getCommission().setScale(1, RoundingMode.DOWN);
        Assertions.assertEquals(expectedCommission, actualCommission);
    }

    @Test
    void shouldCalculateMinCommission() {
        CommissionCalculation commissionCalculation = new CommissionCalculation(null, BigDecimal.valueOf(29.99));

        CommissionCalculationRule limitsRule = new LimitsRule();
        limitsRule.applyRule(commissionCalculation);

        BigDecimal expectedCommission = BigDecimal.valueOf(30.0);
        BigDecimal actualCommission = commissionCalculation.getCommission().setScale(1, RoundingMode.DOWN);
        Assertions.assertEquals(expectedCommission, actualCommission);
    }

    @Test
    void shouldCalculateMaxCommission() {
        CommissionCalculation commissionCalculation = new CommissionCalculation(null, BigDecimal.valueOf(1000.01));

        CommissionCalculationRule limitsRule = new LimitsRule();
        limitsRule.applyRule(commissionCalculation);

        BigDecimal expectedCommission = BigDecimal.valueOf(1000.0);
        BigDecimal actualCommission = commissionCalculation.getCommission().setScale(1, RoundingMode.DOWN);
        Assertions.assertEquals(expectedCommission, actualCommission);
    }
}
