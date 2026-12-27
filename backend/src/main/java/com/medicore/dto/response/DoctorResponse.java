package com.medicore.dto.response;

import java.math.BigDecimal;

/**
 * DTO for doctor response.
 */
public class DoctorResponse {

    private Long id;
    private String doctorId;
    private String name;
    private String specialization;
    private String sex;
    private BigDecimal salary;

    // Constructors
    public DoctorResponse() {
    }

    public DoctorResponse(Long id, String doctorId, String name, String specialization, String sex, BigDecimal salary) {
        this.id = id;
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.sex = sex;
        this.salary = salary;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }
}