package com.hospital.medicalrecord.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MedicalRecordResponse {
    private UUID id;
    private UUID patientId;
    private String patientName;
    private String patientMrn;
    private UUID doctorId;
    private String doctorName;
    private LocalDateTime visitDate;
    private String chiefComplaint;
    private String symptoms;
    private String diagnosis;
    private String icd10Code;
    private String treatmentPlan;
    private String notes;
    private Double systolicBp;
    private Double diastolicBp;
    private Integer heartRate;
    private Double temperature;
    private Double weight;
    private Double height;
    private String respiratoryRate;
    private String oxygenSaturation;
    private LocalDateTime createdAt;
}