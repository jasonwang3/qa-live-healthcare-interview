package com.leansofx.qaserviceuser.common.exception;

import com.leansofx.qaserviceuser.common.response.ApiResponseCode;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

/**
 * 业务异常，用于在 Service 层抛出可预期的错误。
 * 由全局异常处理器转换为统一 ApiResponse 并设置对应 HTTP 状态。
 */
public class BusinessException extends RuntimeException {

    private final ApiResponseCode responseCode;
    private final String customMessage;

    public BusinessException(@NonNull ApiResponseCode responseCode) {
        super(responseCode.getMessage());
        this.responseCode = responseCode;
        this.customMessage = null;
    }

    public BusinessException(@NonNull ApiResponseCode responseCode, @Nullable String customMessage) {
        super(customMessage != null && !customMessage.isBlank() ? customMessage : responseCode.getMessage());
        this.responseCode = responseCode;
        this.customMessage = customMessage;
    }

    @NonNull
    public ApiResponseCode getResponseCode() {
        return responseCode;
    }

    @Nullable
    public String getCustomMessage() {
        return customMessage;
    }
}
