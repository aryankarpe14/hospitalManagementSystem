package com.medicore.dto.response;

import java.math.BigDecimal;

/**
 * DTO for staff response.
 */
public class StaffResponse {

    private Long id;
    private String staffId;
    private String name;
    private String designation;
    private String sex;
    private BigDecimal salary;
    private String department;

    // Constructors
    public StaffResponse() {
    }

    public StaffResponse(Long id, String staffId, String name, String sex, BigDecimal salary, String designation, String department) {
        this.id = id;
        this.staffId = staffId;
        this.name = name;
        this.sex = sex;
        this.salary = salary;
        this.designation = designation;
        this.department = department;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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