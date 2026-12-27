package com.medicore.controller;

import com.medicore.dto.request.LabFacilityRequest;
import com.medicore.dto.response.LabFacilityResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.service.LabFacilityService;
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
 * REST Controller for Lab Facility management.
 * Provides CRUD operations for lab facilities.
 */
@Tag(name = "Lab Facility Controller", description = "Lab facility management endpoints")
@RestController
@RequestMapping("/api/v1/lab-facilities")
public class LabFacilityController {

    @Autowired
    private LabFacilityService labFacilityService;

    @Operation(summary = "Create a new lab facility")
    @PostMapping
    public ResponseEntity<LabFacilityResponse> createLabFacility(@Valid @RequestBody LabFacilityRequest request) {
        LabFacilityResponse response = labFacilityService.createLabFacility(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Get lab facility by ID")
    @GetMapping("/{id}")
    public ResponseEntity<LabFacilityResponse> getLabFacilityById(@PathVariable Long id) {
        LabFacilityResponse response = labFacilityService.getLabFacilityById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all lab facilities with pagination")
    @GetMapping
    public ResponseEntity<PageResponse<LabFacilityResponse>> getAllLabFacilities(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort.Direction dir = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(dir, sort));
        PageResponse<LabFacilityResponse> response = labFacilityService.getAllLabFacilities(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search lab facilities by name")
    @GetMapping("/search")
    public ResponseEntity<PageResponse<LabFacilityResponse>> searchLabFacilities(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        PageResponse<LabFacilityResponse> response = labFacilityService.searchLabFacilities(name, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update lab facility by ID")
    @PutMapping("/{id}")
    public ResponseEntity<LabFacilityResponse> updateLabFacility(
            @PathVariable Long id,
            @Valid @RequestBody LabFacilityRequest request) {
        LabFacilityResponse response = labFacilityService.updateLabFacility(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete lab facility by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLabFacility(@PathVariable Long id) {
        labFacilityService.deleteLabFacility(id);
        return ResponseEntity.noContent().build();
    }
}