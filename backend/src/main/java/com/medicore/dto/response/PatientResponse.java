package com.medicore.dto.response;

import com.medicore.entity.AdmissionStatus;
import com.medicore.entity.Sex;

/**
 * DTO for patient response.
 */
public class PatientResponse {

    private Long id;
    private String patientId;
    private String name;
    private String disease;
    private Sex sex;
    private AdmissionStatus admissionStatus;
    private Integer age;

    // Constructors
    public PatientResponse() {
    }

    public PatientResponse(Long id, String patientId, String name, String disease,
                           Sex sex, AdmissionStatus admissionStatus, Integer age) {
        this.id = id;
        this.patientId = patientId;
        this.name = name;
        this.disease = disease;
        this.sex = sex;
        this.admissionStatus = admissionStatus;
        this.age = age;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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