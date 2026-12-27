package com.medicore.service;

import com.medicore.dto.request.StaffRequest;
import com.medicore.dto.response.StaffResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.entity.Staff;
import com.medicore.exception.DuplicateResourceException;
import com.medicore.exception.ResourceNotFoundException;
import com.medicore.repository.StaffRepository;
import com.medicore.exception.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for Staff management.
 * Handles business logic for staff CRUD operations.
 */
@Service
@Transactional
public class StaffService {

    @Autowired
    private StaffRepository staffRepository;

    public StaffResponse createStaff(StaffRequest request) {
        // Validate staff ID is unique
        if (staffRepository.existsByStaffId(request.getStaffId())) {
            throw new DuplicateResourceException("Staff", "staffId", request.getStaffId());
        }

        Staff staff = new Staff();
        staff.setStaffId(request.getStaffId());
        staff.setName(request.getName());
        staff.setSex(request.getSex());
        staff.setSalary(request.getSalary());
        staff.setDesignation(request.getDesignation());
        staff.setDepartment(request.getDepartment());

        Staff saved = staffRepository.save(staff);
        return toStaffResponse(saved);
    }

    public StaffResponse getStaffById(Long id) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff", "id", id));

        return toStaffResponse(staff);
    }

    public PageResponse<StaffResponse> getAllStaff(Pageable pageable) {
        Page<Staff> page = staffRepository.findAll(pageable);
        return toPageResponse(page);
    }

    public PageResponse<StaffResponse> searchStaff(String name, Pageable pageable) {
        Page<Staff> page = staffRepository.findByNameContainingIgnoreCase(name, pageable);
        return toPageResponse(page);
    }

    public PageResponse<StaffResponse> filterByDesignation(String designation, Pageable pageable) {
        Page<Staff> page = staffRepository.findByDesignation(designation, pageable);
        return toPageResponse(page);
    }

    public PageResponse<StaffResponse> filterByDepartment(String department, Pageable pageable) {
        Page<Staff> page = staffRepository.findByDepartmentContainingIgnoreCase(department, pageable);
        return toPageResponse(page);
    }

    public List<String> getDistinctDesignations() {
        return staffRepository.findDistinctDesignations();
    }

    public List<String> getDistinctDepartments() {
        return staffRepository.findDistinctDepartments();
    }

    public StaffResponse updateStaff(Long id, StaffRequest request) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff", "id", id));

        // Check if staff ID is being changed to an existing one
        if (!staff.getStaffId().equals(request.getStaffId()) &&
                staffRepository.existsByStaffId(request.getStaffId())) {
            throw new DuplicateResourceException("Staff", "staffId", request.getStaffId());
        }

        staff.setStaffId(request.getStaffId());
        staff.setName(request.getName());
        staff.setSex(request.getSex());
        staff.setSalary(request.getSalary());
        staff.setDesignation(request.getDesignation());
        staff.setDepartment(request.getDepartment());

        Staff saved = staffRepository.save(staff);
        return toStaffResponse(saved);
    }

    public void deleteStaff(Long id) {
        Staff staff = staffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff", "id", id));
        staffRepository.delete(staff);
    }

    private StaffResponse toStaffResponse(Staff staff) {
        return new StaffResponse(
                staff.getId(),
                staff.getStaffId(),
                staff.getName(),
                staff.getSex(),
                staff.getSalary(),
                staff.getDesignation(),
                staff.getDepartment()
        );
    }

    private PageResponse<StaffResponse> toPageResponse(Page<Staff> page) {
        List<StaffResponse> responses = page.getContent().stream()
                .map(this::toStaffResponse)
                .collect(Collectors.toList());
        return new PageResponse<>(
                responses,
                page.getTotalElements(),
                page.getTotalPages(),
                page.getNumber(),
                page.getSize(),
                page.isLast(),
                page.isFirst()
        );
    }
}