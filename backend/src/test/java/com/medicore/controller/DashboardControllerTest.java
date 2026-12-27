package com.medicore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.medicore.dto.response.DashboardSummaryResponse;
import com.medicore.service.PatientService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.BDDMockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Tests for DashboardController endpoints.
 */
@WebMvcTest(DashboardController.class)
@ExtendWith(SpringExtension.class)
@ActiveProfiles("test")
class DashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PatientService patientService;

    @Test
    @DisplayName("GET Dashboard Summary - should return dashboard statistics")
    void getDashboardSummary_ShouldReturn200() throws Exception {
        DashboardSummaryResponse mockResponse = new DashboardSummaryResponse(
                100L, 50L, 150L, 10L, 5L, 500L, 5000L, 15
        );

        given(patientService.getDashboardSummary()).willReturn(mockResponse);

        mockMvc.perform(get("/api/v1/dashboard/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalPatients").value(100))
                .andExpect(jsonPath("$.totalDoctors").value(50))
                .andExpect(jsonPath("$.totalStaff").value(150))
                .andExpect(jsonPath("$.totalFacilities").value(10))
                .andExpect(jsonPath("$.totalLabFacilities").value(5))
                .andExpect(jsonPath("$.totalMedicines").value(500))
                .andExpect(jsonPath("$.totalInventoryQuantity").value(5000))
                .andExpect(jsonPath("$.lowStockCount").value(15));
    }
}