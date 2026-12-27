package com.medicore.controller;

import com.medicore.dto.request.StaffRequest;
import com.medicore.dto.response.StaffResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.service.StaffService;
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
 * REST Controller for Staff management.
 * Provides CRUD operations for staff.
 */
@Tag(name = "Staff Controller", description = "Staff management endpoints")
@RestController
@RequestMapping("/api/v1/staff")
public class StaffController {

    @Autowired
    private StaffService staffService;

    @Operation(summary = "Create a new staff member")
    @PostMapping
    public ResponseEntity<StaffResponse> createStaff(@Valid @RequestBody StaffRequest request) {
        StaffResponse response = staffService.createStaff(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(summary = "Get staff member by ID")
    @GetMapping("/{id}")
    public ResponseEntity<StaffResponse> getStaffById(@PathVariable Long id) {
        StaffResponse response = staffService.getStaffById(id);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all staff with pagination")
    @GetMapping
    public ResponseEntity<PageResponse<StaffResponse>> getAllStaff(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort.Direction dir = direction.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(dir, sort));
        PageResponse<StaffResponse> response = staffService.getAllStaff(pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Search staff by name")
    @GetMapping("/search")
    public ResponseEntity<PageResponse<StaffResponse>> searchStaff(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        PageResponse<StaffResponse> response = staffService.searchStaff(name, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Filter staff by designation")
    @GetMapping("/designation")
    public ResponseEntity<PageResponse<StaffResponse>> filterByDesignation(
            @RequestParam String designation,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        PageResponse<StaffResponse> response = staffService.filterByDesignation(designation, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Filter staff by department")
    @GetMapping("/department")
    public ResponseEntity<PageResponse<StaffResponse>> filterByDepartment(
            @RequestParam String department,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        PageResponse<StaffResponse> response = staffService.filterByDepartment(department, pageable);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get distinct designations")
    @GetMapping("/designations")
    public ResponseEntity<List<String>> getDistinctDesignations() {
        List<String> designations = staffService.getDistinctDesignations();
        return ResponseEntity.ok(designations);
    }

    @Operation(summary = "Get distinct departments")
    @GetMapping("/departments")
    public ResponseEntity<List<String>> getDistinctDepartments() {
        List<String> departments = staffService.getDistinctDepartments();
        return ResponseEntity.ok(departments);
    }

    @Operation(summary = "Update staff member by ID")
    @PutMapping("/{id}")
    public ResponseEntity<StaffResponse> updateStaff(
            @PathVariable Long id,
            @Valid @RequestBody StaffRequest request) {
        StaffResponse response = staffService.updateStaff(id, request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete staff member by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStaff(@PathVariable Long id) {
        staffService.deleteStaff(id);
        return ResponseEntity.noContent().build();
    }
}