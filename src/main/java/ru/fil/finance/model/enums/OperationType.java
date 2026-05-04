package ru.fil.finance.model.enums;

import java.util.Arrays;

public enum OperationType {

    TRANSFER,   // перевод

    TOP_UP,     // пополнение

    WITHDRAWAL; // снятие

    public static OperationType of(String operationTypeString) throws IllegalArgumentException {
        if (operationTypeString == null) {
            return null;
        }
        String upperCaseValue = operationTypeString.trim().toUpperCase();
        try {
            return OperationType.valueOf(upperCaseValue);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Invalid operation type: " + upperCaseValue + ". Allowed one of: " + Arrays.toString(values()));
        }
    }
}
