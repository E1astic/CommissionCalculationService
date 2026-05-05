package ru.fil.finance.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.fil.finance.converter.FinancialTransactionConverter;
import ru.fil.finance.exception.LargeAmountException;
import ru.fil.finance.model.dto.TransactionCreateCommand;
import ru.fil.finance.model.dto.TransactionCreateResponse;
import ru.fil.finance.model.entity.FinancialTransaction;
import ru.fil.finance.repository.FinancialTransactionRepository;
import ru.fil.finance.service.commission.CommissionService;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class FinancialTransactionService {

    private final FinancialTransactionRepository tranRepository;
    private final CommissionService commissionService;
    private final FinancialTransactionConverter tranConverter;

    public TransactionCreateResponse getTransactionById(Long trId) {
        FinancialTransaction transaction = tranRepository.findById(trId).orElse(null);
        if (transaction == null) return null;
        return tranConverter.mapToTransactionCreateResponse(transaction);
    }

    public TransactionCreateResponse processTransaction(TransactionCreateCommand transaction) throws LargeAmountException {
        if (transaction.amount().compareTo(BigDecimal.valueOf(200_000)) > 0) {
            throw new LargeAmountException("Amount must be less than or equal to 200 000");
        }
        if (transaction.amount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        BigDecimal commission = commissionService.calculateCommission(transaction);
        BigDecimal totalAmount = transaction.amount().add(commission);

        FinancialTransaction transactionEntity = tranConverter.mapToFinancialTransaction(transaction, commission, totalAmount);
        FinancialTransaction savedEntity = tranRepository.save(transactionEntity);
        return new TransactionCreateResponse(savedEntity.getId(), savedEntity.getCommission(), savedEntity.getTotalAmount());
    }

}
