package com.hospital.prescription.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionRequest {

    @NotNull(message = "Patient ID is required")
    private UUID patientId;

    @NotNull(message = "Doctor ID is required")
    private UUID doctorId;

    private UUID medicalRecordId;

    @NotBlank(message = "Medicine name is required")
    private String medicineName;

    private String dosage;

    private String frequency;

    private Integer durationDays;

    private String instructions;

    private String sideEffects;

    private String notes;

    private LocalDate startDate;

    private LocalDate endDate;
}