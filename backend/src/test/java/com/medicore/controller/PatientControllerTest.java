package com.medicore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.medicore.dto.request.PatientRequest;
import com.medicore.dto.response.PageResponse;
import com.medicore.dto.response.PatientResponse;
import com.medicore.entity.AdmissionStatus;
import com.medicore.entity.Sex;
import com.medicore.exception.DuplicateResourceException;
import com.medicore.exception.ResourceNotFoundException;
import com.medicore.service.PatientService;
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
 * Tests for PatientController endpoints.
 */
@WebMvcTest(PatientController.class)
@ExtendWith(SpringExtension.class)
@ActiveProfiles("test")
class PatientControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private PatientService patientService;

    @Test
    @DisplayName("CREATE Patient - should create patient with valid data")
    void createPatient_ValidData_ShouldReturn201() throws Exception {
        PatientRequest request = new PatientRequest();
        request.setPatientId("PAT007");
        request.setName("Test Patient");
        request.setDisease("Test Disease");
        request.setSex(Sex.MALE);
        request.setAdmissionStatus(AdmissionStatus.ADMITTED);
        request.setAge(30);

        PatientResponse mockResponse = new PatientResponse(
                1L, "PAT007", "Test Patient", "Test Disease", Sex.MALE, AdmissionStatus.ADMITTED, 30
        );

        given(patientService.createPatient(any(PatientRequest.class))).willReturn(mockResponse);

        mockMvc.perform(post("/api/v1/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.patientId").value("PAT007"))
                .andExpect(jsonPath("$.name").value("Test Patient"))
                .andExpect(jsonPath("$.age").value(30));
    }

    @Test
    @DisplayName("GET Patient by ID - should return patient when exists")
    void getPatientById_ExistingId_ShouldReturn200() throws Exception {
        PatientResponse mockResponse = new PatientResponse(
                1L, "PAT007", "Test Patient", "Test Disease", Sex.MALE, AdmissionStatus.ADMITTED, 30
        );

        given(patientService.getPatientById(1L)).willReturn(mockResponse);

        mockMvc.perform(get("/api/v1/patients/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.patientId").value("PAT007"));
    }

    @Test
    @DisplayName("GET Patient by ID - should return 404 when not exists")
    void getPatientById_NonexistentId_ShouldReturn404() throws Exception {
        given(patientService.getPatientById(999L))
                .willThrow(new ResourceNotFoundException("Patient", "id", 999L));

        mockMvc.perform(get("/api/v1/patients/{id}", 999L))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET all Patients - should return paginated list")
    void getAllPatients_ShouldReturn200() throws Exception {
        List<PatientResponse> patients = new ArrayList<>();
        patients.add(new PatientResponse(1L, "PAT001", "John Doe", "Flu", Sex.MALE, AdmissionStatus.DISCHARGED, 45));

        PageResponse<PatientResponse> mockPageResponse =
                new PageResponse<>(patients, 1L, 1, 0, 10, true, false);

        given(patientService.getAllPatients(any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/patients")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.totalElements").value(1));
    }

    @Test
    @DisplayName("SEARCH Patients - should return filtered results")
    void searchPatients_WithName_ShouldReturn200() throws Exception {
        List<PatientResponse> patients = new ArrayList<>();
        patients.add(new PatientResponse(1L, "PAT001", "John Doe", "Flu", Sex.MALE, AdmissionStatus.DISCHARGED, 45));

        PageResponse<PatientResponse> mockPageResponse =
                new PageResponse<>(patients, 1L, 1, 0, 10, true, false);

        given(patientService.searchPatients(eq("John"), any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/patients/search")
                        .param("name", "John"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("UPDATE Patient - should update existing patient")
    void updatePatient_ExistingId_ShouldReturn200() throws Exception {
        PatientRequest request = new PatientRequest();
        request.setPatientId("PAT007");
        request.setName("Updated Name");
        request.setDisease("Updated Disease");
        request.setSex(Sex.MALE);
        request.setAdmissionStatus(AdmissionStatus.ADMITTED);
        request.setAge(30);

        PatientResponse mockResponse = new PatientResponse(
                1L, "PAT007", "Updated Name", "Updated Disease", Sex.MALE, AdmissionStatus.ADMITTED, 30
        );

        given(patientService.updatePatient(eq(1L), any(PatientRequest.class))).willReturn(mockResponse);

        mockMvc.perform(put("/api/v1/patients/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Name"));
    }

    @Test
    @DisplayName("DELETE Patient - should delete existing patient")
    void deletePatient_ExistingId_ShouldReturn24() throws Exception {
        willDoNothing().given(patientService).deletePatient(1L);

        mockMvc.perform(delete("/api/v1/patients/{id}", 1L))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("CREATE Patient - should fail with duplicate patient ID")
    void createPatient_DuplicatePatientId_ShouldReturnConflict() throws Exception {
        PatientRequest request = new PatientRequest();
        request.setPatientId("PAT007");
        request.setName("Duplicate Patient");
        request.setDisease("Test");
        request.setSex(Sex.MALE);
        request.setAdmissionStatus(AdmissionStatus.ADMITTED);
        request.setAge(30);

        given(patientService.createPatient(any(PatientRequest.class)))
                .willThrow(new DuplicateResourceException("Patient", "patientId", "PAT007"));

        mockMvc.perform(post("/api/v1/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isConflict());
    }
}