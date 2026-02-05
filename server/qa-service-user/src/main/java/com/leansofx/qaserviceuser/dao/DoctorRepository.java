package com.leansofx.qaserviceuser.dao;

import com.leansofx.qaserviceuser.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 医生数据访问层。
 * 仅做数据读写，不包含业务逻辑。
 */
@Repository
public interface DoctorRepository extends JpaRepository<Doctor, String> {

    /**
     * 按用户名查询（用于登录等场景）。
     */
    Optional<Doctor> findByUsername(String username);

    /**
     * 按是否在线查询。
     */
    List<Doctor> findByIsActive(Boolean isActive);
}
