package com.medicore.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * JPA Entity for Lab Facility.
 * Fields mapped from original LabFacility.java model class.
 */
@Entity
@Table(name = "lab_facilities")
public class LabFacility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lab_code", nullable = false, unique = true, length = 50)
    private String labCode;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 200)
    private String location;

    @Column(name = "test_type", length = 50)
    private String testType;

    @Column(name = "available_tests", length = 500)
    private String availableTests;

    @Column(name = "turn_around_time", length = 50)
    private String turnAroundTime;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Constructors
    public LabFacility() {
    }

    public LabFacility(String labCode, String name, String location, String testType, String availableTests, String turnAroundTime) {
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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}