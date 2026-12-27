package com.medicore.controller;

import com.medicore.dto.request.FacilityRequest;
import com.medicore.dto.response.FacilityResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.service.FacilityService;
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
 * REST Controller for Facility management.
 * Provides CRUD operations for facilities.
 */
@Tag(name = "Facility Controller", description = "Facility management endpoints")
@RestController
@RequestMapping("/api/v1/facilities")
public class FacilityController {

    @Autowired
    private FacilityService facilityService;

    @Operation(summary = "Create a new facility")
    @PostMapping
    public ResponseEntity<FacilityResponse> createFacility(@Valid @RequestBody FacilityRequest request) {
        FacilityResponse response = facilityService.createFacility(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Get facility by ID")
    @GetMapping("/{id}")
    public ResponseEntity<FacilityResponse> getFacilityById(@PathVariable Long id) {
        FacilityResponse response = facilityService.getFacilityById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all facilities with pagination")
    @GetMapping
    public ResponseEntity<PageResponse<FacilityResponse>> getAllFacilities(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort.Direction dir = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(dir, sort));
        PageResponse<FacilityResponse> response = facilityService.getAllFacilities(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search facilities by name")
    @GetMapping("/search")
    public ResponseEntity<PageResponse<FacilityResponse>> searchFacilities(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        PageResponse<FacilityResponse> response = facilityService.searchFacilities(name, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Filter facilities by location")
    @GetMapping("/location")
    public ResponseEntity<PageResponse<FacilityResponse>> filterByLocation(
            @RequestParam String location,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        PageResponse<FacilityResponse> response = facilityService.filterByLocation(location, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get distinct facility locations")
    @GetMapping("/locations")
    public ResponseEntity<List<String>> getDistinctLocations() {
        List<String> locations = facilityService.getDistinctLocations();
        return ResponseEntity.ok(locations);
    }

    @Operation(summary = "Update facility by ID")
    @PutMapping("/{id}")
    public ResponseEntity<FacilityResponse> updateFacility(
            @PathVariable Long id,
            @Valid @RequestBody FacilityRequest request) {
        FacilityResponse response = facilityService.updateFacility(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete facility by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFacility(@PathVariable Long id) {
        facilityService.deleteFacility(id);
        return ResponseEntity.noContent().build();
    }
}