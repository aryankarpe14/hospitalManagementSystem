package com.medicore.entity;

/**
 * Enum representing patient admission status.
 * Maps from original 'admit_status' field.
 */
public enum AdmissionStatus {
    ADMITTED,
    DISCHARGED,
    REGISTERED,
    OUTPATIENT,
    EMERGENCY
}