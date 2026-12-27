package com.medicore.controller;

import com.medicore.dto.request.DoctorRequest;
import com.medicore.dto.response.DoctorResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.service.DoctorService;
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
 * REST Controller for Doctor management.
 * Provides CRUD operations for doctors.
 */
@Tag(name = "Doctor Controller", description = "Doctor management endpoints")
@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @Operation(summary = "Create a new doctor")
    @PostMapping
    public ResponseEntity<DoctorResponse> createDoctor(@Valid @RequestBody DoctorRequest request) {
        DoctorResponse response = doctorService.createDoctor(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Get doctor by ID")
    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponse> getDoctorById(@PathVariable Long id) {
        DoctorResponse response = doctorService.getDoctorById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all doctors with pagination")
    @GetMapping
    public ResponseEntity<PageResponse<DoctorResponse>> getAllDoctors(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort.Direction dir = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(dir, sort));
        PageResponse<DoctorResponse> response = doctorService.getAllDoctors(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search doctors by name")
    @GetMapping("/search")
    public ResponseEntity<PageResponse<DoctorResponse>> searchDoctors(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        PageResponse<DoctorResponse> response = doctorService.searchDoctors(name, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Filter doctors by specialization")
    @GetMapping("/specialization")
    public ResponseEntity<PageResponse<DoctorResponse>> filterBySpecialization(
            @RequestParam String specialization,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        PageResponse<DoctorResponse> response = doctorService.filterBySpecialization(specialization, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get distinct specializations")
    @GetMapping("/specializations")
    public ResponseEntity<List<String>> getDistinctSpecializations() {
        List<String> specializations = doctorService.getDistinctSpecializations();
        return ResponseEntity.ok(specializations);
    }

    @Operation(summary = "Update doctor by ID")
    @PutMapping("/{id}")
    public ResponseEntity<DoctorResponse> updateDoctor(
            @PathVariable Long id,
            @Valid @RequestBody DoctorRequest request) {
        DoctorResponse response = doctorService.updateDoctor(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete doctor by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }
}