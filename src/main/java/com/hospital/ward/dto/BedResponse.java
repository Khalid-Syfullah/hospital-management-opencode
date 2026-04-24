package com.hospital.ward.dto;

import com.hospital.patient.dto.PatientResponse;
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
public class BedResponse {
    private UUID id;
    private UUID wardId;
    private String wardName;
    private String bedNumber;
    private String status;
    private PatientResponse patient;
    private LocalDateTime admittedAt;
    private LocalDateTime dischargedAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
