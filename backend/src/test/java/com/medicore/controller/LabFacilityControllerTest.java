package com.medicore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.medicore.dto.request.LabFacilityRequest;
import com.medicore.dto.response.LabFacilityResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.exception.ResourceNotFoundException;
import com.medicore.service.LabFacilityService;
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
 * Tests for LabFacilityController endpoints.
 */
@WebMvcTest(LabFacilityController.class)
@ExtendWith(SpringExtension.class)
@ActiveProfiles("test")
class LabFacilityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private LabFacilityService labFacilityService;

    @Test
    @DisplayName("CREATE Lab Facility - should create lab facility with valid data")
    void createLabFacility_ValidData_ShouldReturn201() throws Exception {
        LabFacilityRequest request = new LabFacilityRequest();
        request.setLabCode("LAB001");
        request.setName("Laboratory 1");
        request.setLocation("Building B");
        request.setTestType("Blood Tests");
        request.setAvailableTests("CBC, DM, BS");
        request.setTurnAroundTime("24 hours");

        LabFacilityResponse mockResponse = new LabFacilityResponse(
                1L, "LAB001", "Laboratory 1", "Building B", "Blood Tests", "CBC, DM, BS", "24 hours"
        );

        given(labFacilityService.createLabFacility(any(LabFacilityRequest.class))).willReturn(mockResponse);

        mockMvc.perform(post("/api/v1/lab-facilities")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.labCode").value("LAB001"))
                .andExpect(jsonPath("$.name").value("Laboratory 1"))
                .andExpect(jsonPath("$.location").value("Building B"));
    }

    @Test
    @DisplayName("GET Lab Facility by ID - should return lab facility when exists")
    void getLabFacilityById_ExistingId_ShouldReturn200() throws Exception {
        LabFacilityResponse mockResponse = new LabFacilityResponse(
                1L, "LAB001", "Laboratory 1", "Building B", "Blood Tests", "CBC, DM", "24 hours"
        );

        given(labFacilityService.getLabFacilityById(1L)).willReturn(mockResponse);

        mockMvc.perform(get("/api/v1/lab-facilities/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.labCode").value("LAB001"))
                .andExpect(jsonPath("$.name").value("Laboratory 1"));
    }

    @Test
    @DisplayName("GET Lab Facility by ID - should return 404 when not exists")
    void getLabFacilityById_NonexistentId_ShouldReturn404() throws Exception {
        given(labFacilityService.getLabFacilityById(999L))
                .willThrow(new ResourceNotFoundException("LabFacility", "id", 999L));

        mockMvc.perform(get("/api/v1/lab-facilities/{id}", 999L))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET all Lab Facilities - should return paginated list")
    void getAllLabFacilities_ShouldReturn200() throws Exception {
        List<LabFacilityResponse> facilities = new ArrayList<>();
        facilities.add(new LabFacilityResponse(1L, "LAB001", "Laboratory 1", "Building B", "Blood Tests", "CBC, DM", "24 hours"));

        PageResponse<LabFacilityResponse> mockPageResponse =
                new PageResponse<>(facilities, 1L, 1, 0, 10, true, false);

        given(labFacilityService.getAllLabFacilities(any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/lab-facilities")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.totalElements").value(1));
    }

    @Test
    @DisplayName("SEARCH Lab Facilities - should search by name")
    void searchLabFacilities_ByName_ShouldReturn200() throws Exception {
        List<LabFacilityResponse> facilities = new ArrayList<>();
        facilities.add(new LabFacilityResponse(1L, "LAB001", "Laboratory 1", "Building B", "Blood Tests", "CBC, DM", "24 hours"));

        PageResponse<LabFacilityResponse> mockPageResponse =
                new PageResponse<>(facilities, 1L, 1, 0, 10, true, false);

        given(labFacilityService.searchLabFacilities(eq("Laboratory"), any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/lab-facilities/search")
                        .param("name", "Laboratory"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("UPDATE Lab Facility - should update existing lab facility")
    void updateLabFacility_ExistingId_ShouldReturn200() throws Exception {
        LabFacilityRequest request = new LabFacilityRequest();
        request.setLabCode("LAB002");
        request.setName("Laboratory 2");
        request.setLocation("Building C");
        request.setTestType("Urine Tests");
        request.setAvailableTests("USG, UA");
        request.setTurnAroundTime("48 hours");

        LabFacilityResponse mockResponse = new LabFacilityResponse(
                1L, "LAB002", "Laboratory 2", "Building C", "Urine Tests", "USG, UA", "48 hours"
        );

        given(labFacilityService.updateLabFacility(eq(1L), any(LabFacilityRequest.class))).willReturn(mockResponse);

        mockMvc.perform(put("/api/v1/lab-facilities/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.labCode").value("LAB002"))
                .andExpect(jsonPath("$.name").value("Laboratory 2"));
    }

    @Test
    @DisplayName("UPDATE Lab Facility - should throw exception when not found")
    void updateLabFacility_NonexistentId_ShouldReturn404() throws Exception {
        LabFacilityRequest request = new LabFacilityRequest();
        request.setLabCode("LAB001");
        request.setName("Laboratory 1");
        request.setLocation("Building B");
        request.setTestType("Blood Tests");
        request.setAvailableTests("CBC, DM");
        request.setTurnAroundTime("24 hours");

        given(labFacilityService.updateLabFacility(eq(999L), any(LabFacilityRequest.class)))
                .willThrow(new ResourceNotFoundException("LabFacility", "id", 999L));

        mockMvc.perform(put("/api/v1/lab-facilities/{id}", 999L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE Lab Facility - should delete existing lab facility")
    void deleteLabFacility_ExistingId_ShouldReturn204() throws Exception {
        willDoNothing().given(labFacilityService).deleteLabFacility(1L);

        mockMvc.perform(delete("/api/v1/lab-facilities/{id}", 1L))
                .andExpect(status().isNoContent());
    }
}