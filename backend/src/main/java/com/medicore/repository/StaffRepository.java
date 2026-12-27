package com.medicore.repository;

import com.medicore.entity.Staff;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Repository for Staff entity.
 * Provides CRUD operations and query methods for staff data.
 */
@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {

    /**
     * Find staff by business ID.
     */
    Optional<Staff> findByStaffId(String staffId);

    /**
     * Check if staff ID already exists.
     */
    boolean existsByStaffId(String staffId);

    /**
     * Search staff by name (case-insensitive partial match).
     */
    @Query("SELECT s FROM Staff s WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<Staff> findByNameContainingIgnoreCase(@Param("name") String name, Pageable pageable);

    /**
     * Find staff by designation (case-insensitive).
     */
    @Query("SELECT s FROM Staff s WHERE LOWER(s.designation) LIKE LOWER(CONCAT('%', :designation, '%'))")
    Page<Staff> findByDesignationContainingIgnoreCase(@Param("designation") String designation, Pageable pageable);

    /**
     * Find staff by designation exact match (paginated).
     */
    Page<Staff> findByDesignation(String designation, Pageable pageable);

    /**
     * Find staff by designation exact match.
     */
    List<Staff> findByDesignationIgnoreCase(String designation);

    /**
     * Find staff by sex.
     */
    List<Staff> findBySex(String sex);

    /**
     * Find staff by salary range.
     */
    @Query("SELECT s FROM Staff s WHERE s.salary BETWEEN :minSalary AND :maxSalary")
    Page<Staff> findBySalaryBetween(@Param("minSalary") BigDecimal minSalary, @Param("maxSalary") BigDecimal maxSalary, Pageable pageable);

    /**
     * Find staff by department (case-insensitive partial match).
     */
    @Query("SELECT s FROM Staff s WHERE LOWER(s.department) LIKE LOWER(CONCAT('%', :department, '%'))")
    Page<Staff> findByDepartmentContainingIgnoreCase(@Param("department") String department, Pageable pageable);

    /**
     * Count staff by designation.
     */
    long countByDesignationIgnoreCase(String designation);

    /**
     * Find distinct designations.
     */
    @Query("SELECT DISTINCT s.designation FROM Staff s WHERE s.designation IS NOT NULL AND s.designation != ''")
    List<String> findDistinctDesignations();

    /**
     * Find distinct departments.
     */
    @Query("SELECT DISTINCT s.department FROM Staff s WHERE s.department IS NOT NULL AND s.department != ''")
    List<String> findDistinctDepartments();
}