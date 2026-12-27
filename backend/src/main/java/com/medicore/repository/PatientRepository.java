package com.medicore.repository;

import com.medicore.entity.Patient;
import com.medicore.entity.AdmissionStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Patient entity.
 * Provides CRUD operations and query methods for patient data.
 */
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    /**
     * Find patient by business ID.
     */
    Optional<Patient> findByPatientId(String patientId);

    /**
     * Check if patient ID already exists.
     */
    boolean existsByPatientId(String patientId);

    /**
     * Search patients by name (case-insensitive partial match).
     */
    @Query("SELECT p FROM Patient p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<Patient> findByNameContainingIgnoreCase(@Param("name") String name, Pageable pageable);

    /**
     * Find patients by admission status.
     */
    List<Patient> findByAdmissionStatus(AdmissionStatus admissionStatus);

    /**
     * Count patients by admission status.
     */
    long countByAdmissionStatus(AdmissionStatus admissionStatus);

    /**
     * Find patients by disease (case-insensitive partial match).
     */
    @Query("SELECT p FROM Patient p WHERE LOWER(p.disease) LIKE LOWER(CONCAT('%', :disease, '%'))")
    Page<Patient> findByDiseaseContainingIgnoreCase(@Param("disease") String disease, Pageable pageable);

    /**
     * Find patients by age range.
     */
    @Query("SELECT p FROM Patient p WHERE p.age BETWEEN :minAge AND :maxAge")
    Page<Patient> findByAgeBetween(@Param("minAge") Integer minAge, @Param("maxAge") Integer maxAge, Pageable pageable);
}