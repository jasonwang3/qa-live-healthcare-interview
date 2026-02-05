package com.leansofx.qaserviceuser.common.exception;

import com.leansofx.qaserviceuser.common.response.ApiResponse;
import com.leansofx.qaserviceuser.common.response.ApiResponseCode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.lang.NonNull;

import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 全局异常处理，将各类异常转换为统一 ApiResponse 并设置正确的 HTTP 状态码。
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusinessException(@NonNull BusinessException ex) {
        ApiResponseCode rc = ex.getResponseCode();
        String message = ex.getCustomMessage() != null && !ex.getCustomMessage().isBlank()
                ? ex.getCustomMessage()
                : rc.getMessage();
        log.warn("Business exception: code={}, message={}", rc.getCode(), message);
        return ResponseEntity
                .status(rc.getHttpStatus())
                .body(ApiResponse.fail(rc.getCode(), message));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationException(@NonNull MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + Objects.requireNonNull(e.getDefaultMessage()))
                .collect(Collectors.joining("; "));
        log.warn("Validation failed: {}", message);
        return ResponseEntity
                .status(ApiResponseCode.BAD_REQUEST.getHttpStatus())
                .body(ApiResponse.fail(ApiResponseCode.BAD_REQUEST.getCode(), message));
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ApiResponse<Void>> handleMissingParam(@NonNull MissingServletRequestParameterException ex) {
        String paramName = ex.getParameterName() != null ? ex.getParameterName() : "unknown";
        log.warn("Missing request parameter: {}", paramName);
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.fail(ApiResponseCode.BAD_REQUEST.getCode(),
                        "Missing required parameter: " + paramName));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGenericException(@NonNull Exception ex) {
        log.error("Unhandled exception", ex);
        ApiResponseCode rc = ApiResponseCode.INTERNAL_ERROR;
        return ResponseEntity
                .status(rc.getHttpStatus())
                .body(ApiResponse.fail(rc.getCode(), rc.getMessage()));
    }
}
