package com.medicore.service;

import com.medicore.dto.request.DoctorRequest;
import com.medicore.dto.response.DoctorResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.entity.Doctor;
import com.medicore.exception.DuplicateResourceException;
import com.medicore.exception.ResourceNotFoundException;
import com.medicore.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for Doctor management.
 * Handles business logic for doctor CRUD operations.
 */
@Service
@Transactional
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public DoctorResponse createDoctor(DoctorRequest request) {
        // Validate doctor ID is unique
        if (doctorRepository.existsByDoctorId(request.getDoctorId())) {
            throw new DuplicateResourceException("Doctor", "doctorId", request.getDoctorId());
        }

        Doctor doctor = new Doctor();
        doctor.setDoctorId(request.getDoctorId());
        doctor.setName(request.getName());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setSex(request.getSex());
        doctor.setSalary(request.getSalary());

        Doctor saved = doctorRepository.save(doctor);
        return toDoctorResponse(saved);
    }

    public DoctorResponse getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", "id", id));

        return toDoctorResponse(doctor);
    }

    public PageResponse<DoctorResponse> getAllDoctors(Pageable pageable) {
        Page<Doctor> page = doctorRepository.findAll(pageable);
        return toPageResponse(page);
    }

    public PageResponse<DoctorResponse> searchDoctors(String name, Pageable pageable) {
        Page<Doctor> page = doctorRepository.findByNameContainingIgnoreCase(name, pageable);
        return toPageResponse(page);
    }

    public PageResponse<DoctorResponse> filterBySpecialization(String specialization, Pageable pageable) {
        Page<Doctor> page = doctorRepository.findBySpecializationContainingIgnoreCase(specialization, pageable);
        return toPageResponse(page);
    }

    public List<String> getDistinctSpecializations() {
        return doctorRepository.findDistinctSpecializations();
    }

    public DoctorResponse updateDoctor(Long id, DoctorRequest request) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", "id", id));

        // Check if doctor ID is being changed to an existing one
        if (!doctor.getDoctorId().equals(request.getDoctorId()) &&
                doctorRepository.existsByDoctorId(request.getDoctorId())) {
            throw new DuplicateResourceException("Doctor", "doctorId", request.getDoctorId());
        }

        doctor.setDoctorId(request.getDoctorId());
        doctor.setName(request.getName());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setSex(request.getSex());
        doctor.setSalary(request.getSalary());

        Doctor saved = doctorRepository.save(doctor);
        return toDoctorResponse(saved);
    }

    public void deleteDoctor(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", "id", id));
        doctorRepository.delete(doctor);
    }

    private DoctorResponse toDoctorResponse(Doctor doctor) {
        return new DoctorResponse(
                doctor.getId(),
                doctor.getDoctorId(),
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getSex(),
                doctor.getSalary()
        );
    }

    private PageResponse<DoctorResponse> toPageResponse(Page<Doctor> page) {
        List<DoctorResponse> responses = page.getContent().stream()
                .map(this::toDoctorResponse)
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