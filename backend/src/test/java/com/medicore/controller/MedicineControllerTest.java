package com.medicore.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.medicore.dto.request.MedicineRequest;
import com.medicore.dto.response.MedicineResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.exception.DuplicateResourceException;
import com.medicore.exception.ResourceNotFoundException;
import com.medicore.service.MedicineService;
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
 * Tests for MedicineController endpoints.
 */
@WebMvcTest(MedicineController.class)
@ExtendWith(SpringExtension.class)
@ActiveProfiles("test")
class MedicineControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private MedicineService medicineService;

    @Test
    @DisplayName("CREATE Medicine - should create medicine with valid data")
    void createMedicine_ValidData_ShouldReturn201() throws Exception {
        MedicineRequest request = new MedicineRequest();
        request.setMedicineCode("MED001");
        request.setName("Paracetamol");
        request.setCategory("Pain Relief");
        request.setQuantity(100);
        request.setExpiryDate("2025-06-15");
        request.setPrice(new BigDecimal("10.99"));

        MedicineResponse mockResponse = new MedicineResponse(
                1L, "MED001", "Paracetamol", "Pain Relief",
                "2025-06-15", new BigDecimal("10.99"), 100
        );

        given(medicineService.createMedicine(any(MedicineRequest.class))).willReturn(mockResponse);

        mockMvc.perform(post("/api/v1/medicines")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.medicineCode").value("MED001"))
                .andExpect(jsonPath("$.name").value("Paracetamol"));
    }

    @Test
    @DisplayName("GET Medicine by ID - should return medicine when exists")
    void getMedicineById_ExistingId_ShouldReturn200() throws Exception {
        MedicineResponse mockResponse = new MedicineResponse(
                1L, "MED001", "Paracetamol", "Pain Relief",
                "2025-06-15", new BigDecimal("10.99"), 100
        );

        given(medicineService.getMedicineById(1L)).willReturn(mockResponse);

        mockMvc.perform(get("/api/v1/medicines/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.medicineCode").value("MED001"));
    }

    @Test
    @DisplayName("GET Medicine by ID - should return 404 when not exists")
    void getMedicineById_NonexistentId_ShouldReturn404() throws Exception {
        given(medicineService.getMedicineById(999L))
                .willThrow(new ResourceNotFoundException("Medicine", "id", 999L));

        mockMvc.perform(get("/api/v1/medicines/{id}", 999L))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET all Medicines - should return paginated list")
    void getAllMedicines_ShouldReturn200() throws Exception {
        List<MedicineResponse> medicines = new ArrayList<>();
        medicines.add(new MedicineResponse(
                1L, "MED001", "Paracetamol", "Pain Relief",
                "2025-06-15", new BigDecimal("10.99"), 100
        ));

        PageResponse<MedicineResponse> mockPageResponse =
                new PageResponse<>(medicines, 1L, 1, 0, 10, true, false);

        given(medicineService.getAllMedicines(any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/medicines")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.totalElements").value(1));
    }

    @Test
    @DisplayName("SEARCH Medicines - should return filtered results")
    void searchMedicines_ByName_ShouldReturn200() throws Exception {
        List<MedicineResponse> medicines = new ArrayList<>();
        medicines.add(new MedicineResponse(
                1L, "MED001", "Paracetamol", "Pain Relief",
                "2025-06-15", new BigDecimal("10.99"), 100
        ));

        PageResponse<MedicineResponse> mockPageResponse =
                new PageResponse<>(medicines, 1L, 1, 0, 10, true, false);

        given(medicineService.searchMedicines(eq("Paracetamol"), any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/medicines/search")
                        .param("name", "Paracetamol"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("FILTER Medicines by category - should return filtered results")
    void filterMedicines_ByCategory_ShouldReturn200() throws Exception {
        List<MedicineResponse> medicines = new ArrayList<>();
        medicines.add(new MedicineResponse(
                1L, "MED001", "Paracetamol", "Pain Relief",
                "2025-06-15", new BigDecimal("10.99"), 100
        ));

        PageResponse<MedicineResponse> mockPageResponse =
                new PageResponse<>(medicines, 1L, 1, 0, 10, true, false);

        given(medicineService.searchByCategory(eq("Pain Relief"), any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/medicines/category")
                        .param("category", "Pain Relief"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("GET low stock medicines - should return low stock items")
    void getLowStockMedicines_ShouldReturn200() throws Exception {
        List<MedicineResponse> medicines = new ArrayList<>();
        medicines.add(new MedicineResponse(
                1L, "MED001", "Paracetamol", "Pain Relief",
                "2025-06-15", new BigDecimal("10.99"), 5
        ));

        PageResponse<MedicineResponse> mockPageResponse =
                new PageResponse<>(medicines, 1L, 1, 0, 10, true, false);

        given(medicineService.getLowStockMedicines(any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/medicines/low-stock"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("GET expiring soon medicines - should return expiring items")
    void getExpiringSoonMedicines_ShouldReturn200() throws Exception {
        List<MedicineResponse> medicines = new ArrayList<>();
        medicines.add(new MedicineResponse(
                1L, "MED001", "Paracetamol", "Pain Relief",
                "2025-06-15", new BigDecimal("10.99"), 100
        ));

        PageResponse<MedicineResponse> mockPageResponse =
                new PageResponse<>(medicines, 1L, 1, 0, 10, true, false);

        given(medicineService.getExpiringSoonMedicines(any(org.springframework.data.domain.Pageable.class)))
                .willReturn(mockPageResponse);

        mockMvc.perform(get("/api/v1/medicines/expiring-soon"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray());
    }

    @Test
    @DisplayName("UPDATE Medicine - should update existing medicine")
    void updateMedicine_ExistingId_ShouldReturn200() throws Exception {
        MedicineRequest request = new MedicineRequest();
        request.setMedicineCode("MED001");
        request.setName("Paracetamol 500mg");
        request.setCategory("Pain Relief");
        request.setQuantity(150);
        request.setExpiryDate("2025-06-15");
        request.setPrice(new BigDecimal("12.99"));

        MedicineResponse mockResponse = new MedicineResponse(
                1L, "MED001", "Paracetamol 500mg", "Pain Relief",
                "2025-06-15", new BigDecimal("12.99"), 150
        );

        given(medicineService.updateMedicine(eq(1L), any(MedicineRequest.class))).willReturn(mockResponse);

        mockMvc.perform(put("/api/v1/medicines/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Paracetamol 500mg"));
    }

    @Test
    @DisplayName("DELETE Medicine - should delete existing medicine")
    void deleteMedicine_ExistingId_ShouldReturn204() throws Exception {
        willDoNothing().given(medicineService).deleteMedicine(1L);

        mockMvc.perform(delete("/api/v1/medicines/{id}", 1L))
                .andExpect(status().isNoContent());
    }
}