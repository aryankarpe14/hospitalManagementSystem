package com.medicore.service;

import com.medicore.dto.request.PatientRequest;
import com.medicore.dto.response.DashboardSummaryResponse;
import com.medicore.dto.response.PatientResponse;
import com.medicore.dto.response.PageResponse;
import com.medicore.entity.Patient;
import com.medicore.exception.DuplicateResourceException;
import com.medicore.exception.ResourceNotFoundException;
import com.medicore.repository.PatientRepository;
import com.medicore.repository.DoctorRepository;
import com.medicore.repository.StaffRepository;
import com.medicore.repository.MedicineRepository;
import com.medicore.repository.FacilityRepository;
import com.medicore.repository.LabFacilityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service for Patient management.
 * Handles business logic for patient CRUD operations.
 */
@Service
@Transactional
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private FacilityRepository facilityRepository;

    @Autowired
    private LabFacilityRepository labFacilityRepository;

    public PatientResponse createPatient(PatientRequest request) {
        // Validate patient ID is unique
        if (patientRepository.existsByPatientId(request.getPatientId())) {
            throw new DuplicateResourceException("Patient", "patientId", request.getPatientId());
        }

        Patient patient = new Patient();
        patient.setPatientId(request.getPatientId());
        patient.setName(request.getName());
        patient.setDisease(request.getDisease());
        patient.setSex(request.getSex());
        patient.setAdmissionStatus(request.getAdmissionStatus());
        patient.setAge(request.getAge());

        Patient saved = patientRepository.save(patient);
        return toPatientResponse(saved);
    }

    public PatientResponse getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", "id", id));

        return toPatientResponse(patient);
    }

    public PageResponse<PatientResponse> getAllPatients(Pageable pageable) {
        Page<Patient> page = patientRepository.findAll(pageable);
        return toPageResponse(page);
    }

    public PageResponse<PatientResponse> searchPatients(String name, Pageable pageable) {
        Page<Patient> page = patientRepository.findByNameContainingIgnoreCase(name, pageable);
        return toPageResponse(page);
    }

    public PatientResponse updatePatient(Long id, PatientRequest request) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", "id", id));

        // Check if patient ID is being changed to an existing one
        if (!patient.getPatientId().equals(request.getPatientId()) &&
                patientRepository.existsByPatientId(request.getPatientId())) {
            throw new DuplicateResourceException("Patient", "patientId", request.getPatientId());
        }

        patient.setPatientId(request.getPatientId());
        patient.setName(request.getName());
        patient.setDisease(request.getDisease());
        patient.setSex(request.getSex());
        patient.setAdmissionStatus(request.getAdmissionStatus());
        patient.setAge(request.getAge());

        Patient saved = patientRepository.save(patient);
        return new PatientResponse(
                saved.getId(),
                saved.getPatientId(),
                saved.getName(),
                saved.getDisease(),
                saved.getSex(),
                saved.getAdmissionStatus(),
                saved.getAge()
        );
    }

    public void deletePatient(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", "id", id));
        patientRepository.delete(patient);
    }

    /**
     * Get dashboard summary statistics.
     */
    public DashboardSummaryResponse getDashboardSummary() {
        long totalPatients = patientRepository.count();
        long totalDoctors = doctorRepository.count();
        long totalStaff = staffRepository.count();
        long totalFacilities = facilityRepository.count();
        long totalLabFacilities = labFacilityRepository.count();
        long totalMedicines = medicineRepository.count();
        long totalInventoryQuantity = medicineRepository.sumTotalInventoryQuantity();
        List<com.medicore.entity.Medicine> lowStock = medicineRepository.findLowStockMedicines();
        Integer lowStockCount = (int) lowStock.size();

        return new DashboardSummaryResponse(
                totalPatients,
                totalDoctors,
                totalStaff,
                totalFacilities,
                totalLabFacilities,
                totalMedicines,
                totalInventoryQuantity,
                lowStockCount
        );
    }

    private PatientResponse toPatientResponse(Patient patient) {
        return new PatientResponse(
                patient.getId(),
                patient.getPatientId(),
                patient.getName(),
                patient.getDisease(),
                patient.getSex(),
                patient.getAdmissionStatus(),
                patient.getAge()
        );
    }

    private PageResponse<PatientResponse> toPageResponse(Page<Patient> page) {
        List<PatientResponse> responses = page.getContent().stream()
                .map(this::toPatientResponse)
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