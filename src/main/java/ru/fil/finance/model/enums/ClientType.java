package ru.fil.finance.model.enums;

import java.util.Arrays;

public enum ClientType {

    STANDARD,

    PREMIUM;

    public static ClientType of(String clientTypeString) throws IllegalArgumentException {
        if (clientTypeString == null) {
            return STANDARD;
        }
        String upperCaseValue = clientTypeString.trim().toUpperCase();
        try {
            return ClientType.valueOf(upperCaseValue);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Invalid client type: " + upperCaseValue + ". Allowed one of: " + Arrays.toString(values()));
        }
    }
}
