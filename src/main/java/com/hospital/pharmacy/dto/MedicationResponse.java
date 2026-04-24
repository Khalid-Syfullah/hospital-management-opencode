package com.hospital.pharmacy.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MedicationResponse {
    private UUID id;
    private String name;
    private String genericName;
    private String brandName;
    private String category;
    private String description;
    private String manufacturer;
    private String unit;
    private Integer currentStock;
    private Integer minimumStock;
    private Double unitPrice;
    private LocalDate expiryDate;
    private Boolean requiresPrescription;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
