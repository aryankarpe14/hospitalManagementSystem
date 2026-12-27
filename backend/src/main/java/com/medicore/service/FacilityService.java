package com.medicore.service;

import com.medicore.dto.request.FacilityRequest;
import com.medicore.dto.response.FacilityResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.entity.Facility;
import com.medicore.exception.DuplicateResourceException;
import com.medicore.exception.ResourceNotFoundException;
import com.medicore.repository.FacilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for Facility management.
 * Handles business logic for facility CRUD operations.
 */
@Service
@Transactional
public class FacilityService {

    @Autowired
    private FacilityRepository facilityRepository;

    public FacilityResponse createFacility(FacilityRequest request) {
        // Validate facility code is unique
        if (facilityRepository.existsByFacilityCode(request.getFacilityCode())) {
            throw new DuplicateResourceException("Facility", "facilityCode", request.getFacilityCode());
        }

        Facility facility = new Facility();
        facility.setFacilityCode(request.getFacilityCode());
        facility.setName(request.getName());
        facility.setLocation(request.getLocation());
        facility.setCapacity(request.getCapacity());
        facility.setAvailableBeds(request.getAvailableBeds());

        Facility saved = facilityRepository.save(facility);
        return toFacilityResponse(saved);
    }

    public FacilityResponse getFacilityById(Long id) {
        Facility facility = facilityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Facility", "id", id));

        return toFacilityResponse(facility);
    }

    public PageResponse<FacilityResponse> getAllFacilities(Pageable pageable) {
        Page<Facility> page = facilityRepository.findAll(pageable);
        return toPageResponse(page);
    }

    public PageResponse<FacilityResponse> searchFacilities(String name, Pageable pageable) {
        Page<Facility> page = facilityRepository.findByNameContainingIgnoreCase(name, pageable);
        return toPageResponse(page);
    }

    public PageResponse<FacilityResponse> filterByLocation(String location, Pageable pageable) {
        Page<Facility> page = facilityRepository.findByLocationContainingIgnoreCase(location, pageable);
        return toPageResponse(page);
    }

    public List<String> getDistinctLocations() {
        return facilityRepository.findDistinctLocations();
    }

    public FacilityResponse updateFacility(Long id, FacilityRequest request) {
        Facility facility = facilityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Facility", "id", id));

        // Check if facility code is being changed to an existing one
        if (!facility.getFacilityCode().equals(request.getFacilityCode()) &&
                facilityRepository.existsByFacilityCode(request.getFacilityCode())) {
            throw new DuplicateResourceException("Facility", "facilityCode", request.getFacilityCode());
        }

        facility.setFacilityCode(request.getFacilityCode());
        facility.setName(request.getName());
        facility.setLocation(request.getLocation());
        facility.setCapacity(request.getCapacity());
        facility.setAvailableBeds(request.getAvailableBeds());

        Facility saved = facilityRepository.save(facility);
        return toFacilityResponse(saved);
    }

    public void deleteFacility(Long id) {
        Facility facility = facilityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Facility", "id", id));
        facilityRepository.delete(facility);
    }

    private FacilityResponse toFacilityResponse(Facility facility) {
        return new FacilityResponse(
                facility.getId(),
                facility.getFacilityCode(),
                facility.getName(),
                facility.getLocation(),
                facility.getCapacity(),
                facility.getAvailableBeds()
        );
    }

    private PageResponse<FacilityResponse> toPageResponse(Page<Facility> page) {
        List<FacilityResponse> responses = page.getContent().stream()
                .map(this::toFacilityResponse)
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