package com.medicore.repository;

import com.medicore.entity.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Doctor entity.
 * Provides CRUD operations and query methods for doctor data.
 */
@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    /**
     * Find doctor by business ID.
     */
    Optional<Doctor> findByDoctorId(String doctorId);

    /**
     * Check if doctor ID already exists.
     */
    boolean existsByDoctorId(String doctorId);

    /**
     * Search doctors by name (case-insensitive partial match).
     */
    @Query("SELECT d FROM Doctor d WHERE LOWER(d.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<Doctor> findByNameContainingIgnoreCase(@Param("name") String name, Pageable pageable);

    /**
     * Find doctors by specialization (case-insensitive partial match).
     */
    @Query("SELECT d FROM Doctor d WHERE LOWER(d.specialization) LIKE LOWER(CONCAT('%', :specialization, '%'))")
    Page<Doctor> findBySpecializationContainingIgnoreCase(@Param("specialization") String specialization, Pageable pageable);

    /**
     * Find doctors with sex equal to given value.
     */
    List<Doctor> findBySex(String sex);

    /**
     * Find distinct specializations.
     */
    @Query("SELECT DISTINCT d.specialization FROM Doctor d WHERE d.specialization IS NOT NULL AND d.specialization != ''")
    List<String> findDistinctSpecializations();
}