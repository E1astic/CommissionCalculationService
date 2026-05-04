package ru.fil.finance.exception;

public class LargeAmountException extends RuntimeException {
    public LargeAmountException(String message) {
        super(message);
    }
}
