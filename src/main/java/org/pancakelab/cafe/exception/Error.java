package org.pancakelab.cafe.exception;

public enum Error {
    VALIDATION(1, "Validation error"),
    AUTHENTICATION(2, "Invalid username or password");

    private final int errorCode;
    private final String errorMessage;

    Error(int errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    public int getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }
}
