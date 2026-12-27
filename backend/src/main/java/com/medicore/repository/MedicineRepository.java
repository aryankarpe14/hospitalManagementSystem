package com.medicore.repository;

import com.medicore.entity.Medicine;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Medicine entity.
 * Provides CRUD operations and query methods for medicine inventory.
 */
@Repository
public interface MedicineRepository extends JpaRepository<Medicine, Long> {

    /**
     * Find medicine by name.
     */
    Optional<Medicine> findByNameIgnoreCase(String name);

    /**
     * Search medicines by name (case-insensitive partial match).
     */
    @Query("SELECT m FROM Medicine m WHERE LOWER(m.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<Medicine> findByNameContainingIgnoreCase(@Param("name") String name, Pageable pageable);

    /**
     * Find medicines by category (case-insensitive partial match).
     */
    @Query("SELECT m FROM Medicine m WHERE LOWER(m.category) LIKE LOWER(CONCAT('%', :category, '%'))")
    Page<Medicine> findByCategoryContainingIgnoreCase(@Param("category") String category, Pageable pageable);

    /**
     * Find medicines by company.
     */
    @Query("SELECT m FROM Medicine m WHERE LOWER(m.category) LIKE LOWER(CONCAT('%', :company, '%'))")
    Page<Medicine> findByCompanyContainingIgnoreCase(@Param("company") String company, Pageable pageable);

    /**
     * Find low stock medicines (quantity <= threshold).
     */
    @Query("SELECT m FROM Medicine m WHERE m.quantity <= :threshold ORDER BY m.quantity ASC")
    Page<Medicine> findLowStockMedicines(@Param("threshold") int threshold, Pageable pageable);

    /**
     * Find all medicines with low stock (for dashboard).
     */
    @Query("SELECT m FROM Medicine m WHERE m.quantity <= 10 ORDER BY m.quantity ASC")
    List<Medicine> findLowStockMedicines();

    /**
     * Find medicines with low stock (quantity <= 10) - paginated version.
     */
    @Query("SELECT m FROM Medicine m WHERE m.quantity <= 10 ORDER BY m.quantity ASC")
    Page<Medicine> findLowStockMedicinesPage(Pageable pageable);

    /**
     * Check if medicine exists by medicine code.
     */
    boolean existsByMedicineCode(String medicineCode);

    /**
     * Count total inventory value.
     */
    @Query("SELECT COALESCE(SUM(m.quantity * m.price), 0) FROM Medicine m")
    Long sumTotalInventoryValue();

    /**
     * Count total medicines in inventory.
     */
    @Query("SELECT COALESCE(SUM(m.quantity), 0) FROM Medicine m")
    Long sumTotalQuantity();

    /**
     * Count total inventory quantity (alias for naming consistency).
     */
    @Query("SELECT COALESCE(SUM(m.quantity), 0) FROM Medicine m")
    Long sumTotalInventoryQuantity();

    /**
     * Find medicines expiring soon (placeholder for date-based query).
     * Note: expiryDate is stored as string, would need format parsing for production.
     */
    @Query("SELECT m FROM Medicine m ORDER BY m.expiryDate ASC")
    Page<Medicine> findByExpiryDateOrderAsc(Pageable pageable);
}