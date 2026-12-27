package com.medicore.repository;

import com.medicore.entity.LabFacility;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for LabFacility entity.
 * Provides CRUD operations and query methods for laboratory facilities.
 */
@Repository
public interface LabFacilityRepository extends JpaRepository<LabFacility, Long> {

    /**
     * Find lab facility by lab code.
     */
    Optional<LabFacility> findByLabCode(String labCode);

    /**
     * Find lab facility by name.
     */
    Optional<LabFacility> findByNameIgnoreCase(String name);

    /**
     * Check if lab code already exists.
     */
    boolean existsByLabCode(String labCode);

    /**
     * Search facilities by name.
     */
    Page<LabFacility> findByNameContainingIgnoreCase(String name, Pageable pageable);
}