package com.medicore.dto.request;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * DTO for creating a new doctor.
 * Validation rules based on original models/Doctor.java field constraints.
 */
public class DoctorRequest {

    @NotBlank(message = "Doctor ID is required")
    @Size(max = 20, message = "Doctor ID must be at most 20 characters")
    private String doctorId;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be at most 100 characters")
    private String name;

    @Size(max = 100, message = "Specialization must be at most 100 characters")
    private String specialization;

    @NotBlank(message = "Sex is required")
    @Size(max = 10, message = "Sex must be at most 10 characters")
    private String sex;

    @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be greater than 0")
    @Digits(integer = 10, fraction = 2, message = "Salary must have at most 10 digits and 2 decimal places")
    private BigDecimal salary;

    // Constructors
    public DoctorRequest() {
    }

    public DoctorRequest(String doctorId, String name, String specialization, String sex, BigDecimal salary) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.sex = sex;
        this.salary = salary;
    }

    // Getters and Setters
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