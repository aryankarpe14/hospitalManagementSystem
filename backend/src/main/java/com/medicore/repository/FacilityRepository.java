package com.medicore.repository;

import com.medicore.entity.Facility;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Facility entity.
 * Provides CRUD operations and query methods for hospital facilities.
 */
@Repository
public interface FacilityRepository extends JpaRepository<Facility, Long> {

    /**
     * Find facility by name.
     */
    Optional<Facility> findByNameIgnoreCase(String name);

    /**
     * Check if facility name already exists.
     */
    boolean existsByNameIgnoreCase(String name);

    /**
     * Check if facility code already exists.
     */
    boolean existsByFacilityCode(String facilityCode);

    /**
     * Search facilities by name.
     */
    Page<Facility> findByNameContainingIgnoreCase(String name, Pageable pageable);

    /**
     * Search facilities by location.
     */
    Page<Facility> findByLocationContainingIgnoreCase(String location, Pageable pageable);

    /**
     * Find distinct locations.
     */
    @Query("SELECT DISTINCT f.location FROM Facility f WHERE f.location IS NOT NULL AND f.location != ''")
    List<String> findDistinctLocations();
}