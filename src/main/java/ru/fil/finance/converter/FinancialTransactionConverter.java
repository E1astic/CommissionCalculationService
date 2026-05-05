package ru.fil.finance.converter;

import org.springframework.stereotype.Component;
import ru.fil.finance.model.dto.TransactionCreateCommand;
import ru.fil.finance.model.dto.TransactionCreateRequest;
import ru.fil.finance.model.dto.TransactionCreateResponse;
import ru.fil.finance.model.entity.FinancialTransaction;
import ru.fil.finance.model.enums.ClientType;
import ru.fil.finance.model.enums.OperationType;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Component
public class FinancialTransactionConverter {

    public TransactionCreateCommand mapToTransactionCreateCommand(TransactionCreateRequest request) throws IllegalArgumentException {
        OperationType operationType = OperationType.of(request.operationType());

        String clientTypeReq = request.clientType();
        ClientType clientType = clientTypeReq == null ? ClientType.STANDARD : ClientType.of(clientTypeReq);

        Boolean isInternationalReq = request.isInternational();
        boolean isInternational = isInternationalReq != null && isInternationalReq;

        return new TransactionCreateCommand(clientType, operationType, request.amount(), isInternational);
    }

    public FinancialTransaction mapToFinancialTransaction(
            TransactionCreateCommand tranCreateCommand,
            BigDecimal commission,
            BigDecimal totalAmount
    ) {
        return FinancialTransaction.builder()
                .clientType(tranCreateCommand.clientType())
                .operationType(tranCreateCommand.operationType())
                .isInternational(tranCreateCommand.isInternational())
                .amount(tranCreateCommand.amount())
                .commission(commission)
                .totalAmount(totalAmount)
                .completedAt(OffsetDateTime.now())
                .build();
    }

    public TransactionCreateResponse mapToTransactionCreateResponse(FinancialTransaction transaction) {
        return new TransactionCreateResponse(transaction.getId(), transaction.getCommission(), transaction.getTotalAmount());
    }
}
