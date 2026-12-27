package com.medicore.dto.request;

import jakarta.validation.constraints.*;

/**
 * DTO for creating a new hospital facility.
 * Validation rules based on original models/Facility.java field constraints.
 */
public class FacilityRequest {

    @NotBlank(message = "Facility code is required")
    @Size(max = 50, message = "Facility code must be at most 50 characters")
    private String facilityCode;

    @NotBlank(message = "Facility name is required")
    @Size(max = 100, message = "Facility name must be at most 100 characters")
    private String name;

    @Size(max = 200, message = "Location must be at most 200 characters")
    private String location;

    @Min(value = 0, message = "Capacity must be non-negative")
    private Integer capacity;

    @Min(value = 0, message = "Available beds must be non-negative")
    private Integer availableBeds;

    // Constructors
    public FacilityRequest() {
    }

    public FacilityRequest(String facilityCode, String name, String location, Integer capacity, Integer availableBeds) {
        this.facilityCode = facilityCode;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.availableBeds = availableBeds;
    }

    // Getters and Setters
    public String getFacilityCode() {
        return facilityCode;
    }

    public void setFacilityCode(String facilityCode) {
        this.facilityCode = facilityCode;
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

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getAvailableBeds() {
        return availableBeds;
    }

    public void setAvailableBeds(Integer availableBeds) {
        this.availableBeds = availableBeds;
    }
}