package com.medicore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.medicore.dto.request.DoctorRequest;
import com.medicore.dto.response.DoctorResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.exception.DuplicateResourceException;
import com.medicore.exception.ResourceNotFoundException;
import com.medicore.service.DoctorService;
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
 * Tests for DoctorController endpoints.
 */
@WebMvcTest(DoctorController.class)
@ExtendWith(SpringExtension.class)
@ActiveProfiles("test")
class DoctorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private DoctorService doctorService;

    @Test
    @DisplayName("CREATE Doctor - should create doctor with valid data")
    void createDoctor_ValidData_ShouldReturn201() throws Exception {
        DoctorRequest request = new DoctorRequest();
        request.setDoctorId("DOC001");
        request.setName("Dr. John Smith");
        request.setSpecialization("Cardiology");
        request.setSex("MALE");
        request.setSalary(new BigDecimal("5000.00"));

        DoctorResponse mockResponse = new DoctorResponse(
                1L, "DOC001", "Dr. John Smith", "Cardiology", "MALE", new BigDecimal("5000.00")
        );

        given(doctorService.createDoctor(any(DoctorRequest.class))).willReturn(mockResponse);

        mockMvc.perform(post("/api/v1/doctors")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.doctorId").value("DOC001"))
                .andExpect(jsonPath("$.name").value("Dr. John Smith"));
    }

    @Test
    @DisplayName("GET Doctor by ID - should return doctor when exists")
    void getDoctorById_ExistingId_ShouldReturn200() throws Exception {
        DoctorResponse mockResponse = new DoctorResponse(
                1L, "DOC001", "Dr. John Smith", "Cardiology", "MALE", new BigDecimal("5000.00")
        );

        given(doctorService.getDoctorById(1L)).willReturn(mockResponse);

        mockMvc.perform(get("/api/v1/doctors/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.doctorId").value("DOC001"));
    }

    @Test
    @DisplayName("GET Doctor by ID - should return 404 when not exists")
    void getDoctorById_NonexistentId_ShouldReturn404() throws Exception {
        given(doctorService.getDoctorById(999L))
                .willThrow(new ResourceNotFoundException("Doctor", "id", 999L));

        mockMvc.perform(get("/api/v1/doctors/{id}", 999L))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET all Doctors - should return paginated list")
    void getAllDoctors_ShouldReturn200() throws Exception {
        List<DoctorResponse> doctors = new ArrayList<>();
        doctors.add(new DoctorResponse(1L, "DOC001", "Dr. John Smith", "Cardiology", "MALE", new BigDecimal("5000.00")));

        PageResponse<DoctorResponse> mockPageResponse =
                new PageResponse<>(doctors, 1L, 1, 0, 10, true, false);

        given(doctorService.getAllDoctors(any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/doctors")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.totalElements").value(1));
    }

    @Test
    @DisplayName("FILTER Doctors by specialization - should return filtered results")
    void filterDoctors_BySpecialization_ShouldReturn200() throws Exception {
        List<DoctorResponse> doctors = new ArrayList<>();
        doctors.add(new DoctorResponse(1L, "DOC001", "Dr. John Smith", "Cardiology", "MALE", new BigDecimal("5000.00")));

        PageResponse<DoctorResponse> mockPageResponse =
                new PageResponse<>(doctors, 1L, 1, 0, 10, true, false);

        given(doctorService.filterBySpecialization(eq("Cardiology"), any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/doctors/specialization")
                        .param("specialization", "Cardiology"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("UPDATE Doctor - should update existing doctor")
    void updateDoctor_ExistingId_ShouldReturn200() throws Exception {
        DoctorRequest request = new DoctorRequest();
        request.setDoctorId("DOC001");
        request.setName("Dr. John Smith Updated");
        request.setSpecialization("Cardiology");
        request.setSex("MALE");
        request.setSalary(new BigDecimal("5500.00"));

        DoctorResponse mockResponse = new DoctorResponse(
                1L, "DOC001", "Dr. John Smith Updated", "Cardiology", "MALE", new BigDecimal("5500.00")
        );

        given(doctorService.updateDoctor(eq(1L), any(DoctorRequest.class))).willReturn(mockResponse);

        mockMvc.perform(put("/api/v1/doctors/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Dr. John Smith Updated"));
    }

    @Test
    @DisplayName("DELETE Doctor - should delete existing doctor")
    void deleteDoctor_ExistingId_ShouldReturn204() throws Exception {
        willDoNothing().given(doctorService).deleteDoctor(1L);

        mockMvc.perform(delete("/api/v1/doctors/{id}", 1L))
                .andExpect(status().isNoContent());
    }
}