package com.medicore.service;

import com.medicore.dto.request.MedicineRequest;
import com.medicore.dto.response.MedicineResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.entity.Medicine;
import com.medicore.exception.DuplicateResourceException;
import com.medicore.exception.ResourceNotFoundException;
import com.medicore.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for Medicine management.
 * Handles business logic for medicine CRUD operations.
 */
@Service
@Transactional
public class MedicineService {

    @Autowired
    private MedicineRepository medicineRepository;

    public MedicineResponse createMedicine(MedicineRequest request) {
        // Validate medicine code is unique
        if (medicineRepository.existsByMedicineCode(request.getMedicineCode())) {
            throw new DuplicateResourceException("Medicine", "medicineCode", request.getMedicineCode());
        }

        Medicine medicine = new Medicine();
        medicine.setMedicineCode(request.getMedicineCode());
        medicine.setName(request.getName());
        medicine.setQuantity(request.getQuantity());
        medicine.setExpiryDate(request.getExpiryDate());
        medicine.setCategory(request.getCategory());
        medicine.setPrice(request.getPrice());

        Medicine saved = medicineRepository.save(medicine);
        return toMedicineResponse(saved);
    }

    public MedicineResponse getMedicineById(Long id) {
        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medicine", "id", id));

        return toMedicineResponse(medicine);
    }

    public PageResponse<MedicineResponse> getAllMedicines(Pageable pageable) {
        Page<Medicine> page = medicineRepository.findAll(pageable);
        return toPageResponse(page);
    }

    public PageResponse<MedicineResponse> searchMedicines(String name, Pageable pageable) {
        Page<Medicine> page = medicineRepository.findByNameContainingIgnoreCase(name, pageable);
        return toPageResponse(page);
    }

    public PageResponse<MedicineResponse> searchByCategory(String category, Pageable pageable) {
        Page<Medicine> page = medicineRepository.findByCategoryContainingIgnoreCase(category, pageable);
        return toPageResponse(page);
    }

    private MedicineResponse toMedicineResponse(Medicine medicine) {
        return new MedicineResponse(
                medicine.getId(),
                medicine.getMedicineCode(),
                medicine.getName(),
                medicine.getCategory(),
                medicine.getExpiryDate(),
                medicine.getPrice(),
                medicine.getQuantity()
        );
    }

    private PageResponse<MedicineResponse> toPageResponse(Page<Medicine> page) {
        List<MedicineResponse> responses = page.getContent().stream()
                .map(this::toMedicineResponse)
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

    public MedicineResponse updateMedicine(Long id, MedicineRequest request) {
        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medicine", "id", id));

        // Check if medicine code is being changed to an existing one
        if (!medicine.getMedicineCode().equals(request.getMedicineCode()) &&
                medicineRepository.existsByMedicineCode(request.getMedicineCode())) {
            throw new DuplicateResourceException("Medicine", "medicineCode", request.getMedicineCode());
        }

        medicine.setMedicineCode(request.getMedicineCode());
        medicine.setName(request.getName());
        medicine.setQuantity(request.getQuantity());
        medicine.setExpiryDate(request.getExpiryDate());
        medicine.setCategory(request.getCategory());
        medicine.setPrice(request.getPrice());

        Medicine saved = medicineRepository.save(medicine);
        return toMedicineResponse(saved);
    }

    public MedicineResponse updateInventoryQuantity(Long id, Integer quantity) {
        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medicine", "id", id));

        medicine.setQuantity(medicine.getQuantity() + quantity);
        Medicine saved = medicineRepository.save(medicine);

        return toMedicineResponse(saved);
    }

    public PageResponse<MedicineResponse> getLowStockMedicines(Pageable pageable) {
        Page<Medicine> page = medicineRepository.findLowStockMedicinesPage(pageable);
        return toPageResponse(page);
    }

    public PageResponse<MedicineResponse> getExpiringSoonMedicines(Pageable pageable) {
        Page<Medicine> page = medicineRepository.findByExpiryDateOrderAsc(pageable);
        return toPageResponse(page);
    }

    public void deleteMedicine(Long id) {
        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medicine", "id", id));
        medicineRepository.delete(medicine);
    }
}