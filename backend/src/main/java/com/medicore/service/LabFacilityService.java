package com.medicore.service;

import com.medicore.dto.request.LabFacilityRequest;
import com.medicore.dto.response.LabFacilityResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.entity.LabFacility;
import com.medicore.exception.DuplicateResourceException;
import com.medicore.exception.ResourceNotFoundException;
import com.medicore.repository.LabFacilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for Lab Facility management.
 * Handles business logic for lab facility CRUD operations.
 */
@Service
@Transactional
public class LabFacilityService {

    @Autowired
    private LabFacilityRepository labFacilityRepository;

    public LabFacilityResponse createLabFacility(LabFacilityRequest request) {
        // Validate lab facility ID is unique
        if (labFacilityRepository.existsByLabCode(request.getLabCode())) {
            throw new DuplicateResourceException("LabFacility", "labCode", request.getLabCode());
        }

        LabFacility labFacility = new LabFacility();
        labFacility.setLabCode(request.getLabCode());
        labFacility.setName(request.getName());
        labFacility.setLocation(request.getLocation());
        labFacility.setTestType(request.getTestType());
        labFacility.setAvailableTests(request.getAvailableTests());
        labFacility.setTurnAroundTime(request.getTurnAroundTime());

        LabFacility saved = labFacilityRepository.save(labFacility);
        return toLabFacilityResponse(saved);
    }

    public LabFacilityResponse getLabFacilityById(Long id) {
        LabFacility labFacility = labFacilityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("LabFacility", "id", id));

        return toLabFacilityResponse(labFacility);
    }

    public PageResponse<LabFacilityResponse> getAllLabFacilities(Pageable pageable) {
        Page<LabFacility> page = labFacilityRepository.findAll(pageable);
        return toPageResponse(page);
    }

    public PageResponse<LabFacilityResponse> searchLabFacilities(String name, Pageable pageable) {
        Page<LabFacility> page = labFacilityRepository.findByNameContainingIgnoreCase(name, pageable);
        return toPageResponse(page);
    }

    public LabFacilityResponse updateLabFacility(Long id, LabFacilityRequest request) {
        LabFacility labFacility = labFacilityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("LabFacility", "id", id));

        // Check if lab code is being changed to an existing one
        if (!labFacility.getLabCode().equals(request.getLabCode()) &&
                labFacilityRepository.existsByLabCode(request.getLabCode())) {
            throw new DuplicateResourceException("LabFacility", "labCode", request.getLabCode());
        }

        labFacility.setLabCode(request.getLabCode());
        labFacility.setName(request.getName());
        labFacility.setLocation(request.getLocation());
        labFacility.setTestType(request.getTestType());
        labFacility.setAvailableTests(request.getAvailableTests());
        labFacility.setTurnAroundTime(request.getTurnAroundTime());

        LabFacility saved = labFacilityRepository.save(labFacility);
        return toLabFacilityResponse(saved);
    }

    public void deleteLabFacility(Long id) {
        LabFacility labFacility = labFacilityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("LabFacility", "id", id));
        labFacilityRepository.delete(labFacility);
    }

    private LabFacilityResponse toLabFacilityResponse(LabFacility labFacility) {
        return new LabFacilityResponse(
                labFacility.getId(),
                labFacility.getLabCode(),
                labFacility.getName(),
                labFacility.getLocation(),
                labFacility.getTestType(),
                labFacility.getAvailableTests(),
                labFacility.getTurnAroundTime()
        );
    }

    private PageResponse<LabFacilityResponse> toPageResponse(Page<LabFacility> page) {
        List<LabFacilityResponse> responses = page.getContent().stream()
                .map(this::toLabFacilityResponse)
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