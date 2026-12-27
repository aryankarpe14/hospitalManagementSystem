package com.medicore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.medicore.dto.request.FacilityRequest;
import com.medicore.dto.response.FacilityResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.exception.DuplicateResourceException;
import com.medicore.exception.ResourceNotFoundException;
import com.medicore.service.FacilityService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests for FacilityController endpoints.
 */
@WebMvcTest(FacilityController.class)
@ExtendWith(SpringExtension.class)
@ActiveProfiles("test")
class FacilityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private FacilityService facilityService;

    @Test
    @DisplayName("CREATE Facility - should create facility with valid data")
    void createFacility_ValidData_ShouldReturn201() throws Exception {
        FacilityRequest request = new FacilityRequest();
        request.setFacilityCode("F001");
        request.setName("General Ward");
        request.setLocation("Building A");
        request.setCapacity(50);
        request.setAvailableBeds(45);

        FacilityResponse mockResponse = new FacilityResponse(
                1L, "F001", "General Ward", "Building A", 50, 45
        );

        given(facilityService.createFacility(any(FacilityRequest.class))).willReturn(mockResponse);

        mockMvc.perform(post("/api/v1/facilities")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.facilityCode").value("F001"))
                .andExpect(jsonPath("$.name").value("General Ward"))
                .andExpect(jsonPath("$.location").value("Building A"));
    }

    @Test
    @DisplayName("GET Facility by ID - should return facility when exists")
    void getFacilityById_ExistingId_ShouldReturn200() throws Exception {
        FacilityResponse mockResponse = new FacilityResponse(
                1L, "F001", "General Ward", "Building A", 50, 45
        );

        given(facilityService.getFacilityById(1L)).willReturn(mockResponse);

        mockMvc.perform(get("/api/v1/facilities/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.facilityCode").value("F001"))
                .andExpect(jsonPath("$.name").value("General Ward"));
    }

    @Test
    @DisplayName("GET Facility by ID - should return 404 when not exists")
    void getFacilityById_NonexistentId_ShouldReturn404() throws Exception {
        given(facilityService.getFacilityById(999L))
                .willThrow(new ResourceNotFoundException("Facility", "id", 999L));

        mockMvc.perform(get("/api/v1/facilities/{id}", 999L))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET all Facilities - should return paginated list")
    void getAllFacilities_ShouldReturn200() throws Exception {
        List<FacilityResponse> facilities = new ArrayList<>();
        facilities.add(new FacilityResponse(1L, "F001", "General Ward", "Building A", 50, 45));

        PageResponse<FacilityResponse> mockPageResponse =
                new PageResponse<>(facilities, 1L, 1, 0, 10, true, false);

        given(facilityService.getAllFacilities(any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/facilities")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.totalElements").value(1));
    }

    @Test
    @DisplayName("SEARCH Facilities - should search by name")
    void searchFacilities_ByName_ShouldReturn200() throws Exception {
        List<FacilityResponse> facilities = new ArrayList<>();
        facilities.add(new FacilityResponse(1L, "F001", "General Ward", "Building A", 50, 45));

        PageResponse<FacilityResponse> mockPageResponse =
                new PageResponse<>(facilities, 1L, 1, 0, 10, true, false);

        given(facilityService.searchFacilities(eq("General"), any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/facilities/search")
                        .param("name", "General"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("FILTER Facilities by location - should return filtered results")
    void filterFacilities_ByLocation_ShouldReturn200() throws Exception {
        List<FacilityResponse> facilities = new ArrayList<>();
        facilities.add(new FacilityResponse(1L, "F001", "General Ward", "Building A", 50, 45));

        PageResponse<FacilityResponse> mockPageResponse =
                new PageResponse<>(facilities, 1L, 1, 0, 10, true, false);

        given(facilityService.filterByLocation(eq("Building A"), any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/facilities/location")
                        .param("location", "Building A"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("GET DISTINCT locations - should return all locations")
    void getDistinctLocations_ShouldReturn200() throws Exception {
        List<String> locations = new ArrayList<>();
        locations.add("Building A");
        locations.add("Building B");

        given(facilityService.getDistinctLocations()).willReturn(locations);

        mockMvc.perform(get("/api/v1/facilities/locations"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0]").value("Building A"));
    }

    @Test
    @DisplayName("UPDATE Facility - should update existing facility")
    void updateFacility_ExistingId_ShouldReturn200() throws Exception {
        FacilityRequest request = new FacilityRequest();
        request.setFacilityCode("F002");
        request.setName("Updated Ward");
        request.setLocation("Building B");
        request.setCapacity(60);
        request.setAvailableBeds(55);

        FacilityResponse mockResponse = new FacilityResponse(
                1L, "F002", "Updated Ward", "Building B", 60, 55
        );

        given(facilityService.updateFacility(eq(1L), any(FacilityRequest.class))).willReturn(mockResponse);

        mockMvc.perform(put("/api/v1/facilities/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.facilityCode").value("F002"))
                .andExpect(jsonPath("$.name").value("Updated Ward"));
    }

    @Test
    @DisplayName("UPDATE Facility - should throw exception when facility not found")
    void updateFacility_NonexistentId_ShouldReturn404() throws Exception {
        FacilityRequest request = new FacilityRequest();
        request.setFacilityCode("F001");
        request.setName("General Ward");
        request.setLocation("Building A");
        request.setCapacity(50);
        request.setAvailableBeds(45);

        given(facilityService.updateFacility(eq(999L), any(FacilityRequest.class)))
                .willThrow(new ResourceNotFoundException("Facility", "id", 999L));

        mockMvc.perform(put("/api/v1/facilities/{id}", 999L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE Facility - should delete existing facility")
    void deleteFacility_ExistingId_ShouldReturn204() throws Exception {
        willDoNothing().given(facilityService).deleteFacility(1L);

        mockMvc.perform(delete("/api/v1/facilities/{id}", 1L))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("DELETE Facility - should throw exception when facility not found")
    void deleteFacility_NonexistentId_ShouldReturn404() throws Exception {
        willThrow(new ResourceNotFoundException("Facility", "id", 999L))
                .given(facilityService).deleteFacility(999L);

        mockMvc.perform(delete("/api/v1/facilities/{id}", 999L))
                .andExpect(status().isNotFound());
    }
}