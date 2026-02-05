package com.leansofx.qaserviceuser.common.exception;

import com.leansofx.qaserviceuser.common.response.ApiResponse;
import com.leansofx.qaserviceuser.common.response.ApiResponseCode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;

import static org.assertj.core.api.Assertions.assertThat;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    @DisplayName("handleBusinessException 返回对应 HTTP 状态与错误码")
    void handleBusinessException_returnsCorrectStatusAndBody() {
        BusinessException ex = new BusinessException(ApiResponseCode.NOT_FOUND, "Doctor not found: doc999");

        ResponseEntity<ApiResponse<Void>> res = handler.handleBusinessException(ex);

        assertThat(res.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(res.getBody()).isNotNull();
        assertThat(res.getBody().getCode()).isEqualTo(ApiResponseCode.NOT_FOUND.getCode());
        assertThat(res.getBody().getMessage()).isEqualTo("Doctor not found: doc999");
        assertThat(res.getBody().getData()).isNull();
    }

    @Test
    @DisplayName("handleBusinessException 无 customMessage 时使用 ApiResponseCode.message")
    void handleBusinessException_noCustomMessage_usesCodeMessage() {
        BusinessException ex = new BusinessException(ApiResponseCode.BAD_REQUEST);

        ResponseEntity<ApiResponse<Void>> res = handler.handleBusinessException(ex);

        assertThat(res.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(res.getBody()).isNotNull();
        assertThat(res.getBody().getMessage()).isEqualTo(ApiResponseCode.BAD_REQUEST.getMessage());
    }

    @Test
    @DisplayName("handleMissingParam 返回 400 且 message 包含参数名")
    void handleMissingParam_returns400WithParamName() throws Exception {
        MissingServletRequestParameterException ex =
                new MissingServletRequestParameterException("username", "String");

        ResponseEntity<ApiResponse<Void>> res = handler.handleMissingParam(ex);

        assertThat(res.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(res.getBody()).isNotNull();
        assertThat(res.getBody().getCode()).isEqualTo(ApiResponseCode.BAD_REQUEST.getCode());
        assertThat(res.getBody().getMessage()).contains("username");
    }

    @Test
    @DisplayName("handleGenericException 返回 500 与 INTERNAL_ERROR 码")
    void handleGenericException_returns500() {
        ResponseEntity<ApiResponse<Void>> res = handler.handleGenericException(new RuntimeException("unexpected"));

        assertThat(res.getStatusCode()).isEqualTo(HttpStatus.INTERNAL_SERVER_ERROR);
        assertThat(res.getBody()).isNotNull();
        assertThat(res.getBody().getCode()).isEqualTo(ApiResponseCode.INTERNAL_ERROR.getCode());
        assertThat(res.getBody().getMessage()).isEqualTo(ApiResponseCode.INTERNAL_ERROR.getMessage());
    }
}
