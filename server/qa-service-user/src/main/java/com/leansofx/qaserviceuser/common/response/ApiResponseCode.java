package com.leansofx.qaserviceuser.common.response;

import org.springframework.http.HttpStatus;

/**
 * 统一 API 响应码与 HTTP 状态映射。
 * 业务错误码与 HTTP 类型集中定义，便于前后端约定与维护。
 */
public enum ApiResponseCode {

    /** 成功 */
    SUCCESS(0, "success", HttpStatus.OK),

    /** 请求参数错误 */
    BAD_REQUEST(40001, "Bad request or invalid parameters", HttpStatus.BAD_REQUEST),

    /** 资源不存在 */
    NOT_FOUND(40401, "Resource not found", HttpStatus.NOT_FOUND),

    /** 服务内部错误 */
    INTERNAL_ERROR(50001, "Internal server error", HttpStatus.INTERNAL_SERVER_ERROR),

    /** 数据访问异常 */
    DATA_ACCESS_ERROR(50002, "Data access error", HttpStatus.INTERNAL_SERVER_ERROR);

    private final int code;
    private final String message;
    private final HttpStatus httpStatus;

    ApiResponseCode(int code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
