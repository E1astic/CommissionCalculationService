package ru.fil.finance.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.fil.finance.converter.FinancialTransactionConverter;
import ru.fil.finance.model.dto.TransactionCreateCommand;
import ru.fil.finance.model.dto.TransactionCreateRequest;
import ru.fil.finance.model.dto.TransactionCreateResponse;
import ru.fil.finance.service.FinancialTransactionService;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class FinancialTransactionController {

    private final FinancialTransactionConverter tranConverter;
    private final FinancialTransactionService tranService;

    @GetMapping("/{id}")
    public ResponseEntity<TransactionCreateResponse> getTransactionById(@PathVariable("id") Long id) {
        TransactionCreateResponse response = tranService.getTransactionById(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<TransactionCreateResponse> createFinancialTransaction(
            @RequestBody @Valid TransactionCreateRequest createRequest
    ) {
        TransactionCreateCommand tranCommand = tranConverter.mapToTransactionCreateCommand(createRequest);
        return ResponseEntity.ok(tranService.processTransaction(tranCommand));
    }
}
