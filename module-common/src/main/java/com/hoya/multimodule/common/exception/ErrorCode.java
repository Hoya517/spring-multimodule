package com.hoya.multimodule.common.exception;

public enum ErrorCode {

    NOT_FOUND(404, "Resource not found"),
    INVALID_INPUT(400, "Invalid input value"),
    INTERNAL_SERVER_ERROR(500, "Internal server error");

    private final int status;
    private final String message;

    ErrorCode(int status, String message) {
        this.status = status;
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
