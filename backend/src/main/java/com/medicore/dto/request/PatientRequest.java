package com.medicore.dto.request;

import com.medicore.entity.AdmissionStatus;
import com.medicore.entity.Sex;
import jakarta.validation.constraints.*;

/**
 * DTO for creating a new patient.
 * Validation rules based on original models/Patient.java field constraints.
 */
public class PatientRequest {

    @NotBlank(message = "Patient ID is required")
    @Size(max = 20, message = "Patient ID must be at most 20 characters")
    private String patientId;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be at most 100 characters")
    private String name;

    @Size(max = 200, message = "Disease description must be at most 200 characters")
    private String disease;

    @NotNull(message = "Sex is required")
    private Sex sex;

    @NotNull(message = "Admission status is required")
    private AdmissionStatus admissionStatus;

    @NotNull(message = "Age is required")
    @Min(value = 0, message = "Age must be non-negative")
    @Max(value = 150, message = "Age must be at most 150")
    private Integer age;

    // Constructors
    public PatientRequest() {
    }

    public PatientRequest(String patientId, String name, String disease, Sex sex,
                          AdmissionStatus admissionStatus, Integer age) {
        this.patientId = patientId;
        this.name = name;
        this.disease = disease;
        this.sex = sex;
        this.admissionStatus = admissionStatus;
        this.age = age;
    }

    // Getters and Setters
    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public Sex getSex() {
        return sex;
    }

    public void setSex(Sex sex) {
        this.sex = sex;
    }

    public AdmissionStatus getAdmissionStatus() {
        return admissionStatus;
    }

    public void setAdmissionStatus(AdmissionStatus admissionStatus) {
        this.admissionStatus = admissionStatus;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}