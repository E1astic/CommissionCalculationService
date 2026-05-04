package ru.fil.finance.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.fil.finance.converter.FinanceTransactionConverter;
import ru.fil.finance.model.dto.TransactionCreateCommand;
import ru.fil.finance.model.dto.TransactionCreateRequest;
import ru.fil.finance.model.dto.TransactionCreateResponse;
import ru.fil.finance.service.FinanceTransactionService;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class FinanceTransactionController {

    private final FinanceTransactionConverter tranConverter;
    private final FinanceTransactionService tranService;

    @PostMapping
    public ResponseEntity<TransactionCreateResponse> createFinancialTransaction(
            @RequestBody @Valid TransactionCreateRequest createRequest
    ) {
        TransactionCreateCommand tranCommand = tranConverter.mapToTransactionCreateCommand(createRequest);
        return ResponseEntity.ok(tranService.processTransaction(tranCommand));
    }
}
