package org.pancakelab.cafe.exception;

import java.util.Map;

public class ValidationException extends RuntimeException{
    private final Map<String, String> errorFields;

    public ValidationException(Map<String, String> errorFields) {
        this.errorFields = errorFields;
    }

    public Map<String, String> getErrorFields() {
        return errorFields;
    }
}
