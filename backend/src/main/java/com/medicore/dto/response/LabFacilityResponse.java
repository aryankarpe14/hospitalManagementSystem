package com.medicore.dto.response;

/**
 * DTO for lab facility response.
 */
public class LabFacilityResponse {

    private Long id;
    private String labCode;
    private String name;
    private String location;
    private String testType;
    private String availableTests;
    private String turnAroundTime;

    // Constructors
    public LabFacilityResponse() {
    }

    public LabFacilityResponse(Long id, String labCode, String name, String location, String testType, String availableTests, String turnAroundTime) {
        this.id = id;
        this.labCode = labCode;
        this.name = name;
        this.location = location;
        this.testType = testType;
        this.availableTests = availableTests;
        this.turnAroundTime = turnAroundTime;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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