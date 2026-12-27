package com.medicore.dto.request;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * DTO for creating a new staff member.
 * Validation rules based on original models/Staff.java field constraints
 * and CLI salary validation (> 500).
 */
public class StaffRequest {

    @NotBlank(message = "Staff ID is required")
    @Size(max = 20, message = "Staff ID must be at most 20 characters")
    private String staffId;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be at most 100 characters")
    private String name;

    @NotBlank(message = "Designation is required")
    @Size(max = 50, message = "Designation must be at most 50 characters")
    private String designation;

    @NotBlank(message = "Sex is required")
    @Size(max = 10, message = "Sex must be at most 10 characters")
    private String sex;

    @DecimalMin(value = "500.01", message = "Salary must be at least 501")
    @Digits(integer = 10, fraction = 2, message = "Salary must have at most 10 digits and 2 decimal places")
    private BigDecimal salary;

    @Size(max = 100, message = "Department must be at most 100 characters")
    private String department;

    // Constructors
    public StaffRequest() {
    }

    public StaffRequest(String staffId, String name, String designation, String sex, BigDecimal salary, String department) {
        this.staffId = staffId;
        this.name = name;
        this.designation = designation;
        this.sex = sex;
        this.salary = salary;
        this.department = department;
    }

    // Getters and Setters
    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}