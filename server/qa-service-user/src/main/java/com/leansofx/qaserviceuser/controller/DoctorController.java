package com.leansofx.qaserviceuser.controller;

import com.leansofx.qaserviceuser.common.response.ApiResponse;
import com.leansofx.qaserviceuser.dto.DoctorDTO;
import com.leansofx.qaserviceuser.service.DoctorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 医生相关 API，供前端医生列表页及联调使用。
 * 返回格式统一为 ApiResponse。
 */
@RestController
@RequestMapping(value = "/api/doctors", produces = MediaType.APPLICATION_JSON_VALUE)
public class DoctorController {

    private static final Logger log = LoggerFactory.getLogger(DoctorController.class);

    private final DoctorService doctorService;

    public DoctorController(@NonNull DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    /**
     * 获取医生列表（支持仅在线）。
     * GET /api/doctors
     * GET /api/doctors?activeOnly=true
     */
    @GetMapping
    public ApiResponse<List<DoctorDTO>> listDoctors(
            @RequestParam(value = "activeOnly", required = false, defaultValue = "false") Boolean activeOnly) {
        log.info("DoctorController.listDoctors activeOnly={}", activeOnly);
        List<DoctorDTO> list = Boolean.TRUE.equals(activeOnly)
                ? doctorService.listActiveDoctors()
                : doctorService.listAllDoctors();
        return ApiResponse.success(list);
    }

    /**
     * 按 id 获取医生。
     * GET /api/doctors/{id}
     */
    @GetMapping("/{id}")
    public ApiResponse<DoctorDTO> getDoctorById(@PathVariable("id") String id) {
        log.info("DoctorController.getDoctorById id={}", id);
        DoctorDTO doctor = doctorService.getById(id);
        return ApiResponse.success(doctor);
    }

    /**
     * 按用户名获取医生（用于诊室等页面）。
     * GET /api/doctors/by-username?username=dr-zhang-wei
     */
    @GetMapping("/by-username")
    public ApiResponse<DoctorDTO> getDoctorByUsername(@RequestParam("username") String username) {
        log.info("DoctorController.getDoctorByUsername username={}", username);
        DoctorDTO doctor = doctorService.getByUsername(username);
        return ApiResponse.success(doctor);
    }
}
