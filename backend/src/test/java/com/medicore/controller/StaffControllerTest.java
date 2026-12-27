package com.medicore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.medicore.dto.request.StaffRequest;
import com.medicore.dto.response.PageResponse;
import com.medicore.dto.response.StaffResponse;
import com.medicore.exception.DuplicateResourceException;
import com.medicore.exception.ResourceNotFoundException;
import com.medicore.service.StaffService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests for StaffController endpoints.
 */
@WebMvcTest(StaffController.class)
@ExtendWith(SpringExtension.class)
@ActiveProfiles("test")
class StaffControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private StaffService staffService;

    @Test
    @DisplayName("CREATE Staff - should create staff with valid data")
    void createStaff_ValidData_ShouldReturn201() throws Exception {
        StaffRequest request = new StaffRequest();
        request.setStaffId("STF001");
        request.setName("Jane Doe");
        request.setDesignation("Nurse");
        request.setSex("FEMALE");
        request.setSalary(new BigDecimal("600.00"));
        request.setDepartment("General Ward");

        StaffResponse mockResponse = new StaffResponse(
                1L, "STF001", "Jane Doe", "FEMALE", new BigDecimal("600.00"), "Nurse", "General Ward"
        );

        given(staffService.createStaff(any(StaffRequest.class))).willReturn(mockResponse);

        mockMvc.perform(post("/api/v1/staff")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.staffId").value("STF001"))
                .andExpect(jsonPath("$.name").value("Jane Doe"));
    }

    @Test
    @DisplayName("GET Staff by ID - should return staff when exists")
    void getStaffById_ExistingId_ShouldReturn200() throws Exception {
        StaffResponse mockResponse = new StaffResponse(
                1L, "STF001", "Jane Doe", "FEMALE", new BigDecimal("600.00"), "Nurse", "General Ward"
        );

        given(staffService.getStaffById(1L)).willReturn(mockResponse);

        mockMvc.perform(get("/api/v1/staff/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.staffId").value("STF001"));
    }

    @Test
    @DisplayName("GET Staff by ID - should return 404 when not exists")
    void getStaffById_NonexistentId_ShouldReturn404() throws Exception {
        given(staffService.getStaffById(999L))
                .willThrow(new ResourceNotFoundException("Staff", "id", 999L));

        mockMvc.perform(get("/api/v1/staff/{id}", 999L))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET all Staff - should return paginated list")
    void getAllStaff_ShouldReturn200() throws Exception {
        List<StaffResponse> staff = new ArrayList<>();
        staff.add(new StaffResponse(1L, "STF001", "Jane Doe", "FEMALE", new BigDecimal("600.00"), "Nurse", "General Ward"));

        PageResponse<StaffResponse> mockPageResponse =
                new PageResponse<>(staff, 1L, 1, 0, 10, true, false);

        given(staffService.getAllStaff(any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/staff")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.totalElements").value(1));
    }

    @Test
    @DisplayName("FILTER Staff by designation - should return filtered results")
    void filterStaff_ByDesignation_ShouldReturn200() throws Exception {
        List<StaffResponse> staff = new ArrayList<>();
        staff.add(new StaffResponse(1L, "STF001", "Jane Doe", "FEMALE", new BigDecimal("600.00"), "Nurse", "General Ward"));

        PageResponse<StaffResponse> mockPageResponse =
                new PageResponse<>(staff, 1L, 1, 0, 10, true, false);

        given(staffService.filterByDesignation(eq("Nurse"), any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/staff/designation")
                        .param("designation", "Nurse"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("FILTER Staff by department - should return filtered results")
    void filterStaff_ByDepartment_ShouldReturn200() throws Exception {
        List<StaffResponse> staff = new ArrayList<>();
        staff.add(new StaffResponse(1L, "STF001", "Jane Doe", "FEMALE", new BigDecimal("600.00"), "Nurse", "General Ward"));

        PageResponse<StaffResponse> mockPageResponse =
                new PageResponse<>(staff, 1L, 1, 0, 10, true, false);

        given(staffService.filterByDepartment(eq("General Ward"), any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/staff/department")
                        .param("department", "General Ward"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("UPDATE Staff - should update existing staff")
    void updateStaff_ExistingId_ShouldReturn200() throws Exception {
        StaffRequest request = new StaffRequest();
        request.setStaffId("STF001");
        request.setName("Jane Doe Updated");
        request.setDesignation("Senior Nurse");
        request.setSex("FEMALE");
        request.setSalary(new BigDecimal("700.00"));
        request.setDepartment("ICU");

        StaffResponse mockResponse = new StaffResponse(
                1L, "STF001", "Jane Doe Updated", "FEMALE", new BigDecimal("700.00"), "Senior Nurse", "ICU"
        );

        given(staffService.updateStaff(eq(1L), any(StaffRequest.class))).willReturn(mockResponse);

        mockMvc.perform(put("/api/v1/staff/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.designation").value("Senior Nurse"));
    }

    @Test
    @DisplayName("DELETE Staff - should delete existing staff")
    void deleteStaff_ExistingId_ShouldReturn204() throws Exception {
        willDoNothing().given(staffService).deleteStaff(1L);

        mockMvc.perform(delete("/api/v1/staff/{id}", 1L))
                .andExpect(status().isNoContent());
    }
}