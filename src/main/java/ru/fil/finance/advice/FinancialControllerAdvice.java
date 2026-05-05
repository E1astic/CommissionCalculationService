package ru.fil.finance.advice;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.fil.finance.exception.LargeAmountException;

import java.util.stream.Collectors;

@RestControllerAdvice
public class FinancialControllerAdvice {

    @ExceptionHandler({IllegalArgumentException.class, LargeAmountException.class})
    public ResponseEntity<String> handleException(Exception e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleException(MethodArgumentNotValidException e) {
        return ResponseEntity.badRequest().body(e.getBindingResult()
                .getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                        .collect(Collectors.joining("; "))
        );
    }
}
