package com.medicore.controller;

import com.medicore.dto.response.DashboardSummaryResponse;
import com.medicore.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for Dashboard operations.
 * Provides summary statistics for the hospital management system.
 */
@Tag(name = "Dashboard Controller", description = "Dashboard summary endpoints")
@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {

    @Autowired
    private PatientService patientService;

    @Operation(summary = "Get dashboard summary statistics")
    @GetMapping("/summary")
    public ResponseEntity<DashboardSummaryResponse> getDashboardSummary() {
        DashboardSummaryResponse response = patientService.getDashboardSummary();
        return ResponseEntity.ok(response);
    }
}