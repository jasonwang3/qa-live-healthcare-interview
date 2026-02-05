package com.leansofx.qaserviceuser.controller;

import com.leansofx.qaserviceuser.common.response.ApiResponse;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/cors")
    public ApiResponse<Map<String, Object>> testCors() {
        return ApiResponse.success(Map.of(
                "message", "CORS configuration is working!",
                "timestamp", System.currentTimeMillis(),
                "service", "qa-service-user"
        ));
    }

    @PostMapping("/cors")
    public ApiResponse<Map<String, Object>> testCorsPost(@RequestBody(required = false) @Nullable Map<String, Object> data) {
        Map<String, Object> safeData = data != null ? data : Collections.emptyMap();
        return ApiResponse.success(Map.of(
                "message", "POST request with CORS is working!",
                "receivedData", safeData,
                "timestamp", System.currentTimeMillis(),
                "service", "qa-service-user"
        ));
    }

    @RequestMapping(value = "/cors", method = RequestMethod.OPTIONS)
    public void handleOptions() {
        // Spring Boot 会自动处理 OPTIONS 请求
    }
}