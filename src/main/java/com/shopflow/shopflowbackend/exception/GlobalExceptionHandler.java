package com.shopflow.shopflowbackend.exception;

import com.shopflow.shopflowbackend.dto.response.ApiResponse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AppException.class)
    public ResponseEntity<ApiResponse<Object>> handleAppException(AppException ex) {
        ErrorCode errorCode = ex.getErrorCode();
        return ResponseEntity.status(errorCode.getHttpStatus())
                .body(ApiResponse.error(errorCode));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleConstraintViolation(ConstraintViolationException ex) {
        Map<String, String> errors = ex.getConstraintViolations().stream()
                .collect(Collectors.toMap(
                        v -> v.getPropertyPath().toString(),
                        v -> resolveMessage(v.getMessage()),
                        (a, b) -> a
                ));
        return ResponseEntity.badRequest()
                .body(ApiResponse.<Map<String, String>>builder()
                        .success(false)
                        .code(400)
                        .message("Validation failed")
                        .data(errors)
                        .timestamp(Instant.now())
                        .build());
    }

        @ExceptionHandler(DataIntegrityViolationException.class)
        public ResponseEntity<ApiResponse<Object>> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
                ErrorCode errorCode = mapDbConstraintToErrorCode(ex);
                return ResponseEntity.status(errorCode.getHttpStatus())
                                .body(ApiResponse.error(errorCode));
        }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiResponse<Object>> handleBadCredentials(BadCredentialsException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(ApiResponse.error(ErrorCode.UNAUTHENTICATED));
    }

    @ExceptionHandler(DisabledException.class)
    public ResponseEntity<ApiResponse<Object>> handleDisabled(DisabledException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(ApiResponse.error(ErrorCode.UNAUTHENTICATED));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = ex.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        fieldError -> resolveMessage(fieldError.getDefaultMessage()),
                        (a, b) -> a
                ));
        return ResponseEntity.badRequest()
                .body(ApiResponse.<Map<String, String>>builder()
                        .success(false)
                        .code(400)
                        .message("Validation failed")
                        .data(errors)
                        .timestamp(Instant.now())
                        .build());
    }

    private String resolveMessage(String messageKey) {
        try {
            return ErrorCode.valueOf(messageKey).getMessage();
        } catch (IllegalArgumentException e) {
            return messageKey;
        }
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Object>> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.badRequest()
                .body(ApiResponse.<Object>builder()
                        .success(false)
                        .code(400)
                        .message(ex.getMessage())
                        .timestamp(Instant.now())
                        .build());
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ApiResponse<Object>> handleMissingParam(MissingServletRequestParameterException ex) {
        String message = "Required parameter '" + ex.getParameterName() + "' of type '"
                + ex.getParameterType() + "' is missing";
        return ResponseEntity.badRequest()
                .body(ApiResponse.<Object>builder()
                        .success(false)
                        .code(400)
                        .message(message)
                        .timestamp(Instant.now())
                        .build());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleUnexpected(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error(ErrorCode.UNCATEGORIZED_EXCEPTION));
    }

        private ErrorCode mapDbConstraintToErrorCode(DataIntegrityViolationException ex) {
                String message = extractRootCauseMessage(ex).toLowerCase(Locale.ROOT);

                if (message.contains("uk_products_slug")) {
                        return ErrorCode.PRODUCT_SLUG_EXISTED;
                }

                if (message.contains("uk_products_name")) {
                        return ErrorCode.PRODUCT_NAME_EXISTED;
                }

                return ErrorCode.UNCATEGORIZED_EXCEPTION;
        }

        private String extractRootCauseMessage(Throwable throwable) {
                Throwable current = throwable;
                while (current.getCause() != null && current.getCause() != current) {
                        current = current.getCause();
                }
                return current.getMessage() != null ? current.getMessage() : throwable.getMessage();
        }
}
