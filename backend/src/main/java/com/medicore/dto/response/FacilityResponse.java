package com.medicore.dto.response;

/**
 * DTO for facility response.
 */
public class FacilityResponse {

    private Long id;
    private String facilityCode;
    private String name;
    private String location;
    private Integer capacity;
    private Integer availableBeds;

    // Constructors
    public FacilityResponse() {
    }

    public FacilityResponse(Long id, String facilityCode, String name, String location, Integer capacity, Integer availableBeds) {
        this.id = id;
        this.facilityCode = facilityCode;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.availableBeds = availableBeds;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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