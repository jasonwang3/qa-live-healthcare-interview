package com.leansofx.qaserviceuser.entity;

import com.leansofx.qaserviceuser.entity.converter.StringListConverter;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;

import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 医生实体，与表 doctor 一一对应。
 * 字段与前端 Doctors 页面及 doctor-user-list 数据结构保持一致。
 */
@Entity
@Table(name = "doctor")
public class Doctor {

    @Id
    @Column(name = "id", length = 32, nullable = false)
    private String id;

    @Column(name = "username", length = 64, nullable = false, unique = true)
    private String username;

    @Column(name = "password", length = 128, nullable = false)
    private String password;

    @Column(name = "name", length = 64, nullable = false)
    private String name;

    @Column(name = "title", length = 64, nullable = false)
    private String title;

    @Column(name = "department", length = 64, nullable = false)
    private String department;

    @Column(name = "avatar", length = 512)
    private String avatar;

    @Column(name = "experience", length = 128)
    private String experience;

    @Column(name = "specialties", columnDefinition = "JSON")
    @Convert(converter = StringListConverter.class)
    private List<String> specialties = new ArrayList<>();

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    public Doctor() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Nullable
    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(@Nullable String avatar) {
        this.avatar = avatar;
    }

    @Nullable
    public String getExperience() {
        return experience;
    }

    public void setExperience(@Nullable String experience) {
        this.experience = experience;
    }

    @NonNull
    public List<String> getSpecialties() {
        return specialties != null ? specialties : new ArrayList<>();
    }

    public void setSpecialties(@Nullable List<String> specialties) {
        this.specialties = specialties != null ? specialties : new ArrayList<>();
    }

    public Boolean getIsActive() {
        return isActive != null ? isActive : false;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive != null ? isActive : false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Doctor doctor = (Doctor) o;
        return Objects.equals(id, doctor.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
