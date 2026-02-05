package com.leansofx.qaserviceuser.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

/**
 * 统一 API 返回格式。
 * 所有接口均使用此结构返回，便于前端统一解析与错误处理。
 *
 * @param <T> 业务数据泛型
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public final class ApiResponse<T> {

    private final int code;
    private final String message;
    private final T data;

    private ApiResponse(int code, @NonNull String message, @Nullable T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    @NonNull
    public String getMessage() {
        return message;
    }

    @Nullable
    public T getData() {
        return data;
    }

    // --- 静态工厂方法 ---

    public static <T> ApiResponse<T> success(@Nullable T data) {
        ApiResponseCode rc = ApiResponseCode.SUCCESS;
        return new ApiResponse<>(rc.getCode(), rc.getMessage(), data);
    }

    public static <T> ApiResponse<T> success() {
        return success(null);
    }

    public static <T> ApiResponse<T> fail(@NonNull ApiResponseCode responseCode) {
        return new ApiResponse<>(
                responseCode.getCode(),
                responseCode.getMessage(),
                null
        );
    }

    public static <T> ApiResponse<T> fail(@NonNull ApiResponseCode responseCode, @Nullable String customMessage) {
        String msg = customMessage != null && !customMessage.isBlank()
                ? customMessage
                : responseCode.getMessage();
        return new ApiResponse<>(responseCode.getCode(), msg, null);
    }

    public static <T> ApiResponse<T> fail(int code, @NonNull String message) {
        return new ApiResponse<>(code, message, null);
    }
}
