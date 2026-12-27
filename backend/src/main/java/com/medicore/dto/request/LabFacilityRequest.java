package com.medicore.dto.request;

import jakarta.validation.constraints.*;

/**
 * DTO for creating a new lab facility.
 * Validation rules based on original models/LabFacility.java field constraints.
 */
public class LabFacilityRequest {

    @NotBlank(message = "Lab code is required")
    @Size(max = 50, message = "Lab code must be at most 50 characters")
    private String labCode;

    @NotBlank(message = "Lab name is required")
    @Size(max = 100, message = "Lab name must be at most 100 characters")
    private String name;

    @Size(max = 200, message = "Location must be at most 200 characters")
    private String location;

    @Size(max = 50, message = "Test type must be at most 50 characters")
    private String testType;

    @Size(max = 500, message = "Available tests must be at most 500 characters")
    private String availableTests;

    @Size(max = 50, message = "Turn around time must be at most 50 characters")
    private String turnAroundTime;

    // Constructors
    public LabFacilityRequest() {
    }

    public LabFacilityRequest(String labCode, String name, String location, String testType, String availableTests, String turnAroundTime) {
        this.labCode = labCode;
        this.name = name;
        this.location = location;
        this.testType = testType;
        this.availableTests = availableTests;
        this.turnAroundTime = turnAroundTime;
    }

    // Getters and Setters
    public String getLabCode() {
        return labCode;
    }

    public void setLabCode(String labCode) {
        this.labCode = labCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getTestType() {
        return testType;
    }

    public void setTestType(String testType) {
        this.testType = testType;
    }

    public String getAvailableTests() {
        return availableTests;
    }

    public void setAvailableTests(String availableTests) {
        this.availableTests = availableTests;
    }

    public String getTurnAroundTime() {
        return turnAroundTime;
    }

    public void setTurnAroundTime(String turnAroundTime) {
        this.turnAroundTime = turnAroundTime;
    }
}