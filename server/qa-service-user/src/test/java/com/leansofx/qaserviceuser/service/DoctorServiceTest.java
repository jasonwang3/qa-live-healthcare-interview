package com.leansofx.qaserviceuser.service;

import com.leansofx.qaserviceuser.common.exception.BusinessException;
import com.leansofx.qaserviceuser.common.response.ApiResponseCode;
import com.leansofx.qaserviceuser.dao.DoctorRepository;
import com.leansofx.qaserviceuser.dto.DoctorDTO;
import com.leansofx.qaserviceuser.entity.Doctor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DoctorServiceTest {

    @Mock
    private DoctorRepository doctorRepository;

    @InjectMocks
    private DoctorService doctorService;

    private static Doctor createDoctor(String id, String username, String name, boolean isActive) {
        Doctor d = new Doctor();
        d.setId(id);
        d.setUsername(username);
        d.setName(name);
        d.setTitle("主任医师");
        d.setDepartment("心内科");
        d.setIsActive(isActive);
        d.setSpecialties(List.of("高血压"));
        return d;
    }

    @Test
    @DisplayName("listAllDoctors 返回全部 DTO 列表")
    void listAllDoctors_returnsAllAsDtos() {
        Doctor doc = createDoctor("doc001", "dr-zhang", "张伟医生", true);
        when(doctorRepository.findAll()).thenReturn(List.of(doc));

        List<DoctorDTO> result = doctorService.listAllDoctors();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo("doc001");
        assertThat(result.get(0).getUsername()).isEqualTo("dr-zhang");
        assertThat(result.get(0).getName()).isEqualTo("张伟医生");
        assertThat(result.get(0).getSpecialties()).containsExactly("高血压");
        verify(doctorRepository).findAll();
    }

    @Test
    @DisplayName("listAllDoctors 当 repository 返回 null 时返回空列表")
    void listAllDoctors_nullFromRepo_returnsEmptyList() {
        when(doctorRepository.findAll()).thenReturn(null);

        List<DoctorDTO> result = doctorService.listAllDoctors();

        assertThat(result).isEmpty();
    }

    @Test
    @DisplayName("getById 存在时返回 DTO")
    void getById_exists_returnsDto() {
        Doctor doc = createDoctor("doc001", "dr-zhang", "张伟医生", true);
        when(doctorRepository.findById("doc001")).thenReturn(Optional.of(doc));

        DoctorDTO result = doctorService.getById("doc001");

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo("doc001");
        assertThat(result.getName()).isEqualTo("张伟医生");
        verify(doctorRepository).findById("doc001");
    }

    @Test
    @DisplayName("getById 不存在时抛出 BusinessException NOT_FOUND")
    void getById_notFound_throwsBusinessException() {
        when(doctorRepository.findById("notexist")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> doctorService.getById("notexist"))
                .isInstanceOf(BusinessException.class)
                .satisfies(ex -> {
                    BusinessException be = (BusinessException) ex;
                    assertThat(be.getResponseCode()).isEqualTo(ApiResponseCode.NOT_FOUND);
                });
    }

    @Test
    @DisplayName("getById 传入空或空白 id 时抛出 BAD_REQUEST")
    void getById_blankId_throwsBadRequest() {
        assertThatThrownBy(() -> doctorService.getById(null))
                .isInstanceOf(BusinessException.class)
                .satisfies(ex -> assertThat(((BusinessException) ex).getResponseCode()).isEqualTo(ApiResponseCode.BAD_REQUEST));

        assertThatThrownBy(() -> doctorService.getById("   "))
                .isInstanceOf(BusinessException.class)
                .satisfies(ex -> assertThat(((BusinessException) ex).getResponseCode()).isEqualTo(ApiResponseCode.BAD_REQUEST));
    }

    @Test
    @DisplayName("getByUsername 存在时返回 DTO")
    void getByUsername_exists_returnsDto() {
        Doctor doc = createDoctor("doc001", "dr-zhang-wei", "张伟医生", true);
        when(doctorRepository.findByUsername("dr-zhang-wei")).thenReturn(Optional.of(doc));

        DoctorDTO result = doctorService.getByUsername("dr-zhang-wei");

        assertThat(result).isNotNull();
        assertThat(result.getUsername()).isEqualTo("dr-zhang-wei");
        verify(doctorRepository).findByUsername("dr-zhang-wei");
    }

    @Test
    @DisplayName("getByUsername 传入空或空白时抛出 BAD_REQUEST")
    void getByUsername_blank_throwsBadRequest() {
        assertThatThrownBy(() -> doctorService.getByUsername(null))
                .isInstanceOf(BusinessException.class)
                .satisfies(ex -> assertThat(((BusinessException) ex).getResponseCode()).isEqualTo(ApiResponseCode.BAD_REQUEST));
    }

    @Test
    @DisplayName("listActiveDoctors 只返回在线医生")
    void listActiveDoctors_returnsOnlyActive() {
        Doctor active = createDoctor("doc001", "dr-a", "医生A", true);
        when(doctorRepository.findByIsActive(true)).thenReturn(List.of(active));

        List<DoctorDTO> result = doctorService.listActiveDoctors();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getIsActive()).isTrue();
        verify(doctorRepository).findByIsActive(true);
    }
}
