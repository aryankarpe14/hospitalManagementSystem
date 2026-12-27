package com.medicore.controller;

import com.medicore.dto.request.MedicineRequest;
import com.medicore.dto.response.MedicineResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.service.MedicineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Medicine management.
 * Provides CRUD operations for medicines.
 */
@Tag(name = "Medicine Controller", description = "Medicine management endpoints")
@RestController
@RequestMapping("/api/v1/medicines")
public class MedicineController {

    @Autowired
    private MedicineService medicineService;

    @Operation(summary = "Create a new medicine")
    @PostMapping
    public ResponseEntity<MedicineResponse> createMedicine(@Valid @RequestBody MedicineRequest request) {
        MedicineResponse response = medicineService.createMedicine(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Get medicine by ID")
    @GetMapping("/{id}")
    public ResponseEntity<MedicineResponse> getMedicineById(@PathVariable Long id) {
        MedicineResponse response = medicineService.getMedicineById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all medicines with pagination")
    @GetMapping
    public ResponseEntity<PageResponse<MedicineResponse>> getAllMedicines(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort.Direction dir = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(dir, sort));
        PageResponse<MedicineResponse> response = medicineService.getAllMedicines(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search medicines by name")
    @GetMapping("/search")
    public ResponseEntity<PageResponse<MedicineResponse>> searchMedicines(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        PageResponse<MedicineResponse> response = medicineService.searchMedicines(name, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search medicines by category")
    @GetMapping("/category")
    public ResponseEntity<PageResponse<MedicineResponse>> searchByCategory(
            @RequestParam String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        PageResponse<MedicineResponse> response = medicineService.searchByCategory(category, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get low stock medicines")
    @GetMapping("/low-stock")
    public ResponseEntity<PageResponse<MedicineResponse>> getLowStockMedicines(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        PageResponse<MedicineResponse> response = medicineService.getLowStockMedicines(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get expiring soon medicines")
    @GetMapping("/expiring-soon")
    public ResponseEntity<PageResponse<MedicineResponse>> getExpiringSoonMedicines(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        PageResponse<MedicineResponse> response = medicineService.getExpiringSoonMedicines(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update medicine by ID")
    @PutMapping("/{id}")
    public ResponseEntity<MedicineResponse> updateMedicine(
            @PathVariable Long id,
            @Valid @RequestBody MedicineRequest request) {
        MedicineResponse response = medicineService.updateMedicine(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update medicine inventory quantity")
    @PatchMapping("/{id}/inventory")
    public ResponseEntity<MedicineResponse> updateInventoryQuantity(
            @PathVariable Long id,
            @RequestParam Integer quantity) {
        MedicineResponse response = medicineService.updateInventoryQuantity(id, quantity);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete medicine by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicine(@PathVariable Long id) {
        medicineService.deleteMedicine(id);
        return ResponseEntity.noContent().build();
    }
}