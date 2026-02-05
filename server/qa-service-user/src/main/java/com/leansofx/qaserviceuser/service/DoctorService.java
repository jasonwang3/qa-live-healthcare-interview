package com.leansofx.qaserviceuser.service;

import com.leansofx.qaserviceuser.common.exception.BusinessException;
import com.leansofx.qaserviceuser.common.response.ApiResponseCode;
import com.leansofx.qaserviceuser.dao.DoctorRepository;
import com.leansofx.qaserviceuser.dto.DoctorDTO;
import com.leansofx.qaserviceuser.entity.Doctor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 医生业务逻辑层。
 * 负责列表查询、单条查询等，并做空指针防护与关键节点日志。
 */
@Service
public class DoctorService {

    private static final Logger log = LoggerFactory.getLogger(DoctorService.class);

    private final DoctorRepository doctorRepository;

    public DoctorService(@NonNull DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    /**
     * 查询所有医生列表（供前端医生页展示）。
     */
    @Transactional(readOnly = true)
    @NonNull
    public List<DoctorDTO> listAllDoctors() {
        log.info("DoctorService.listAllDoctors start");
        List<Doctor> entities = doctorRepository.findAll();
        if (entities == null) {
            entities = new ArrayList<>();
        }
        List<DoctorDTO> result = entities.stream()
                .map(this::toDTO)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        log.info("DoctorService.listAllDoctors end, size={}", result.size());
        return result;
    }

    /**
     * 按 id 查询医生，不存在则抛业务异常。
     */
    @Transactional(readOnly = true)
    @NonNull
    public DoctorDTO getById(String id) {
        if (id == null || id.isBlank()) {
            log.warn("DoctorService.getById called with empty id");
            throw new BusinessException(ApiResponseCode.BAD_REQUEST, "Doctor id is required");
        }
        log.debug("DoctorService.getById id={}", id);
        Doctor entity = doctorRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Doctor not found: id={}", id);
                    return new BusinessException(ApiResponseCode.NOT_FOUND, "Doctor not found: " + id);
                });
        return toDTO(entity);
    }

    /**
     * 按用户名查询医生，不存在则抛业务异常。
     */
    @Transactional(readOnly = true)
    @NonNull
    public DoctorDTO getByUsername(String username) {
        if (username == null || username.isBlank()) {
            log.warn("DoctorService.getByUsername called with empty username");
            throw new BusinessException(ApiResponseCode.BAD_REQUEST, "Username is required");
        }
        log.debug("DoctorService.getByUsername username={}", username);
        Doctor entity = doctorRepository.findByUsername(username)
                .orElseThrow(() -> {
                    log.warn("Doctor not found: username={}", username);
                    return new BusinessException(ApiResponseCode.NOT_FOUND, "Doctor not found: " + username);
                });
        return toDTO(entity);
    }

    /**
     * 仅查询在线医生。
     */
    @Transactional(readOnly = true)
    @NonNull
    public List<DoctorDTO> listActiveDoctors() {
        log.info("DoctorService.listActiveDoctors start");
        List<Doctor> entities = doctorRepository.findByIsActive(true);
        if (entities == null) {
            entities = new ArrayList<>();
        }
        List<DoctorDTO> result = entities.stream()
                .map(this::toDTO)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        log.info("DoctorService.listActiveDoctors end, size={}", result.size());
        return result;
    }

    /**
     * Entity 转 DTO，避免空指针并统一不返回密码。
     */
    @Nullable
    private DoctorDTO toDTO(@Nullable Doctor entity) {
        if (entity == null) {
            return null;
        }
        DoctorDTO dto = new DoctorDTO();
        dto.setId(entity.getId());
        dto.setUsername(entity.getUsername());
        dto.setName(entity.getName());
        dto.setTitle(entity.getTitle());
        dto.setDepartment(entity.getDepartment());
        dto.setAvatar(entity.getAvatar());
        dto.setExperience(entity.getExperience());
        dto.setSpecialties(entity.getSpecialties());
        dto.setIsActive(entity.getIsActive());
        return dto;
    }
}
