package com.shopflow.shopflowbackend.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    // Auth
    USER_NOT_EXISTED(1001,            "User does not exist",                             HttpStatus.NOT_FOUND),
    PASSWORD_INVALID(1002,            "Password must be at least 8 characters",          HttpStatus.BAD_REQUEST),
    USER_EXISTED(1003,                "Username already exists",                         HttpStatus.CONFLICT),
    UNAUTHENTICATED(1004,             "Unauthenticated",                                 HttpStatus.UNAUTHORIZED),
    EMAIL_EXISTED(1005,               "Email already exists",                            HttpStatus.CONFLICT),
    INVALID_TOKEN(1006,               "Invalid or expired token",                        HttpStatus.UNAUTHORIZED),

    // Category
    NAME_CATEGORY_INVALID(2001,       "Category name must not be blank",                 HttpStatus.BAD_REQUEST),
    NAME_SIZE_CATEGORY_INVALID(2002,  "Category name must be between 3 and 100 characters", HttpStatus.BAD_REQUEST),
    SLUG_CATEGORY_INVALID(2003,       "Category slug must not be blank",                 HttpStatus.BAD_REQUEST),
    CATEGORY_NOT_EXISTED(2004,        "Category does not exist",                         HttpStatus.NOT_FOUND),
    CATEGORY_SLUG_EXISTED(2005,       "Category slug already exists",                    HttpStatus.CONFLICT),
    CATEGORY_NAME_EXISTED(2006,       "Category name already exists",                    HttpStatus.CONFLICT),
    CATEGORY_PARENT_INVALID(2007,     "Category cannot be its own parent",               HttpStatus.BAD_REQUEST),
    CATEGORY_HAS_CHILDREN(2008,       "Category still has active subcategories",         HttpStatus.BAD_REQUEST),

    // Product
    PRODUCT_NAME_INVALID(3001,        "Product name must not be blank",                  HttpStatus.BAD_REQUEST),
    PRODUCT_NAME_SIZE_INVALID(3002,   "Product name must be between 3 and 255 characters", HttpStatus.BAD_REQUEST),
    PRODUCT_SLUG_INVALID(3003,        "Product slug must not be blank",                  HttpStatus.BAD_REQUEST),
    PRODUCT_PRICE_INVALID(3004,       "Product price must be greater than 0",            HttpStatus.BAD_REQUEST),
    PRODUCT_STOCK_INVALID(3005,       "Product stock quantity must be at least 0",       HttpStatus.BAD_REQUEST),
    PRODUCT_CATEGORY_INVALID(3006,    "Product category must not be null",               HttpStatus.BAD_REQUEST),
    PRODUCT_NOT_EXISTED(3007,         "Product does not exist",                          HttpStatus.NOT_FOUND),
    PRODUCT_SLUG_EXISTED(3008,        "Product slug already exists",                     HttpStatus.CONFLICT),
    PRODUCT_NAME_EXISTED(3009,        "Product name already exists",                     HttpStatus.CONFLICT),
    PRODUCT_IMAGE_URL_INVALID(3010,   "Product image URL must not be blank",             HttpStatus.BAD_REQUEST),

    UNCATEGORIZED_EXCEPTION(9999,     "An unexpected error occurred",                    HttpStatus.INTERNAL_SERVER_ERROR),

    // Common
    ACCESS_DENIED(1007,               "Access denied",                                   HttpStatus.FORBIDDEN);

    private final int code;
    private final String message;
    private final HttpStatus httpStatus;

    ErrorCode(int code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }
}
