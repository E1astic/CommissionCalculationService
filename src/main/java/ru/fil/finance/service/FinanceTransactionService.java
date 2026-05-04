package ru.fil.finance.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.fil.finance.converter.FinanceTransactionConverter;
import ru.fil.finance.exception.LargeAmountException;
import ru.fil.finance.model.dto.TransactionCreateCommand;
import ru.fil.finance.model.dto.TransactionCreateResponse;
import ru.fil.finance.model.entity.FinanceTransaction;
import ru.fil.finance.repository.FinanceTransactionRepository;
import ru.fil.finance.service.commission.CommissionService;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class FinanceTransactionService {

    private final FinanceTransactionRepository tranRepository;
    private final CommissionService commissionService;
    private final FinanceTransactionConverter tranConverter;

    public TransactionCreateResponse processTransaction(TransactionCreateCommand transaction) throws LargeAmountException {
        if (transaction.amount().compareTo(BigDecimal.valueOf(200_000)) > 0) {
            throw new LargeAmountException("Amount must be less than or equal to 200 000");
        }

        BigDecimal commission = commissionService.calculateCommission(transaction);
        BigDecimal totalAmount = transaction.amount().add(commission);

        FinanceTransaction transactionEntity = tranConverter.mapToFinanceTransaction(transaction, commission, totalAmount);
        FinanceTransaction savedEntity = tranRepository.save(transactionEntity);
        return new TransactionCreateResponse(savedEntity.getCommission(), savedEntity.getTotalAmount());
    }

}
