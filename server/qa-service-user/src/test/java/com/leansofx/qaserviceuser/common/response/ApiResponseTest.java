package com.leansofx.qaserviceuser.common.response;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ApiResponseTest {

    @Test
    @DisplayName("success(data) 返回 code=0、message=success、data 为传入值")
    void success_withData() {
        ApiResponse<String> res = ApiResponse.success("hello");

        assertThat(res.getCode()).isEqualTo(ApiResponseCode.SUCCESS.getCode());
        assertThat(res.getMessage()).isEqualTo("success");
        assertThat(res.getData()).isEqualTo("hello");
    }

    @Test
    @DisplayName("success() 无参时 data 为 null")
    void success_noData() {
        ApiResponse<Void> res = ApiResponse.success();

        assertThat(res.getCode()).isEqualTo(0);
        assertThat(res.getData()).isNull();
    }

    @Test
    @DisplayName("fail(ApiResponseCode) 返回对应 code 和 message、data 为 null")
    void fail_withCode() {
        ApiResponse<Void> res = ApiResponse.fail(ApiResponseCode.NOT_FOUND);

        assertThat(res.getCode()).isEqualTo(ApiResponseCode.NOT_FOUND.getCode());
        assertThat(res.getMessage()).isEqualTo(ApiResponseCode.NOT_FOUND.getMessage());
        assertThat(res.getData()).isNull();
    }

    @Test
    @DisplayName("fail(ApiResponseCode, customMessage) 使用自定义 message")
    void fail_withCustomMessage() {
        ApiResponse<Void> res = ApiResponse.fail(ApiResponseCode.BAD_REQUEST, "id is required");

        assertThat(res.getCode()).isEqualTo(ApiResponseCode.BAD_REQUEST.getCode());
        assertThat(res.getMessage()).isEqualTo("id is required");
        assertThat(res.getData()).isNull();
    }

    @Test
    @DisplayName("fail(code, message) 使用指定 code 和 message")
    void fail_withCodeAndMessage() {
        ApiResponse<Void> res = ApiResponse.fail(40001, "Invalid param");

        assertThat(res.getCode()).isEqualTo(40001);
        assertThat(res.getMessage()).isEqualTo("Invalid param");
        assertThat(res.getData()).isNull();
    }
}
