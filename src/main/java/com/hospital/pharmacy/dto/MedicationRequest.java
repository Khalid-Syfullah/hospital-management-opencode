package com.hospital.pharmacy.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MedicationRequest {

    @NotBlank(message = "Name is required")
    private String name;

    private String genericName;

    private String brandName;

    @NotBlank(message = "Category is required")
    private String category;

    private String description;

    private String manufacturer;

    private String unit;

    private Integer currentStock;

    private Integer minimumStock;

    private Double unitPrice;

    private LocalDate expiryDate;

    private Boolean requiresPrescription;
}
