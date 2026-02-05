package com.leansofx.qaserviceuser.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.leansofx.qaserviceuser.common.exception.BusinessException;
import com.leansofx.qaserviceuser.common.exception.GlobalExceptionHandler;
import com.leansofx.qaserviceuser.common.response.ApiResponseCode;
import com.leansofx.qaserviceuser.dto.DoctorDTO;
import com.leansofx.qaserviceuser.service.DoctorService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DoctorController.class)
@Import(GlobalExceptionHandler.class)
class DoctorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private DoctorService doctorService;

    @Test
    @DisplayName("GET /api/doctors 返回全部医生列表且 code=0")
    void listDoctors_returnsAllDoctors() throws Exception {
        DoctorDTO dto = new DoctorDTO();
        dto.setId("doc001");
        dto.setUsername("dr-zhang-wei");
        dto.setName("张伟医生");
        dto.setDepartment("心内科");
        when(doctorService.listAllDoctors()).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/doctors").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.code").value(0))
                .andExpect(jsonPath("$.message").value("success"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[0].id").value("doc001"))
                .andExpect(jsonPath("$.data[0].username").value("dr-zhang-wei"));

        verify(doctorService).listAllDoctors();
    }

    @Test
    @DisplayName("GET /api/doctors?activeOnly=true 调用 listActiveDoctors")
    void listDoctors_activeOnly_callsListActiveDoctors() throws Exception {
        when(doctorService.listActiveDoctors()).thenReturn(List.of());

        mockMvc.perform(get("/api/doctors").param("activeOnly", "true").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(0))
                .andExpect(jsonPath("$.data").isArray());

        verify(doctorService).listActiveDoctors();
    }

    @Test
    @DisplayName("GET /api/doctors/{id} 返回单个医生")
    void getDoctorById_returnsDoctor() throws Exception {
        DoctorDTO dto = new DoctorDTO();
        dto.setId("doc001");
        dto.setUsername("dr-zhang-wei");
        dto.setName("张伟医生");
        when(doctorService.getById("doc001")).thenReturn(dto);

        mockMvc.perform(get("/api/doctors/doc001").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(0))
                .andExpect(jsonPath("$.data.id").value("doc001"))
                .andExpect(jsonPath("$.data.name").value("张伟医生"));

        verify(doctorService).getById("doc001");
    }

    @Test
    @DisplayName("GET /api/doctors/by-username 返回单个医生")
    void getDoctorByUsername_returnsDoctor() throws Exception {
        DoctorDTO dto = new DoctorDTO();
        dto.setId("doc001");
        dto.setUsername("dr-zhang-wei");
        when(doctorService.getByUsername("dr-zhang-wei")).thenReturn(dto);

        mockMvc.perform(get("/api/doctors/by-username").param("username", "dr-zhang-wei").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(0))
                .andExpect(jsonPath("$.data.username").value("dr-zhang-wei"));

        verify(doctorService).getByUsername("dr-zhang-wei");
    }

    @Test
    @DisplayName("GET /api/doctors/{id} 当医生不存在时返回 404")
    void getDoctorById_notFound_returns404() throws Exception {
        when(doctorService.getById("notexist"))
                .thenThrow(new BusinessException(ApiResponseCode.NOT_FOUND, "Doctor not found: notexist"));

        mockMvc.perform(get("/api/doctors/notexist").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value(ApiResponseCode.NOT_FOUND.getCode()))
                .andExpect(jsonPath("$.message").value("Doctor not found: notexist"));
    }
}
