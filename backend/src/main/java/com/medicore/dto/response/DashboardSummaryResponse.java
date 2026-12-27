package com.medicore.dto.response;

/**
 * DTO for dashboard summary response.
 * Contains aggregated statistics from all modules.
 */
public class DashboardSummaryResponse {

    private long totalPatients;
    private long totalDoctors;
    private long totalStaff;
    private long totalFacilities;
    private long totalLabFacilities;
    private long totalMedicines;
    private long totalInventoryQuantity;
    private Integer lowStockCount;

    // Constructors
    public DashboardSummaryResponse() {
    }

    public DashboardSummaryResponse(long totalPatients, long totalDoctors, long totalStaff,
                                    long totalFacilities, long totalLabFacilities,
                                    long totalMedicines, long totalInventoryQuantity, Integer lowStockCount) {
        this.totalPatients = totalPatients;
        this.totalDoctors = totalDoctors;
        this.totalStaff = totalStaff;
        this.totalFacilities = totalFacilities;
        this.totalLabFacilities = totalLabFacilities;
        this.totalMedicines = totalMedicines;
        this.totalInventoryQuantity = totalInventoryQuantity;
        this.lowStockCount = lowStockCount;
    }

    // Getters and Setters
    public long getTotalPatients() {
        return totalPatients;
    }

    public void setTotalPatients(long totalPatients) {
        this.totalPatients = totalPatients;
    }

    public long getTotalDoctors() {
        return totalDoctors;
    }

    public void setTotalDoctors(long totalDoctors) {
        this.totalDoctors = totalDoctors;
    }

    public long getTotalStaff() {
        return totalStaff;
    }

    public void setTotalStaff(long totalStaff) {
        this.totalStaff = totalStaff;
    }

    public long getTotalFacilities() {
        return totalFacilities;
    }

    public void setTotalFacilities(long totalFacilities) {
        this.totalFacilities = totalFacilities;
    }

    public long getTotalLabFacilities() {
        return totalLabFacilities;
    }

    public void setTotalLabFacilities(long totalLabFacilities) {
        this.totalLabFacilities = totalLabFacilities;
    }

    public long getTotalMedicines() {
        return totalMedicines;
    }

    public void setTotalMedicines(long totalMedicines) {
        this.totalMedicines = totalMedicines;
    }

    public long getTotalInventoryQuantity() {
        return totalInventoryQuantity;
    }

    public void setTotalInventoryQuantity(long totalInventoryQuantity) {
        this.totalInventoryQuantity = totalInventoryQuantity;
    }

    public Integer getLowStockCount() {
        return lowStockCount;
    }

    public void setLowStockCount(Integer lowStockCount) {
        this.lowStockCount = lowStockCount;
    }
}