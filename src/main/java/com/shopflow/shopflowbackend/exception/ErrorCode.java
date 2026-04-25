package com.shopflow.shopflowbackend.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    USER_NOT_EXISTED(1001,       "User does not exist",                    HttpStatus.NOT_FOUND),
    PASSWORD_INVALID(1002,       "Password must be at least 8 characters", HttpStatus.BAD_REQUEST),
    USER_EXISTED(1003,           "Username already exists",                HttpStatus.CONFLICT),
    UNAUTHENTICATED(1004,        "Unauthenticated",                        HttpStatus.UNAUTHORIZED),
    EMAIL_EXISTED(1005,          "Email already exists",                   HttpStatus.CONFLICT),
    INVALID_TOKEN(1006,          "Invalid or expired token",               HttpStatus.UNAUTHORIZED),
    ACCESS_DENIED(1007,          "Access denied",                          HttpStatus.FORBIDDEN),
    UNCATEGORIZED_EXCEPTION(9999,"An unexpected error occurred",           HttpStatus.INTERNAL_SERVER_ERROR);

    private final int code;
    private final String message;
    private final HttpStatus httpStatus;

    ErrorCode(int code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }
}
