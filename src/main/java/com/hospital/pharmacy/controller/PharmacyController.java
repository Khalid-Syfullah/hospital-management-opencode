package com.hospital.pharmacy.controller;

import com.hospital.common.ApiResponse;
import com.hospital.pharmacy.dto.MedicationRequest;
import com.hospital.pharmacy.dto.MedicationResponse;
import com.hospital.pharmacy.service.PharmacyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/pharmacy")
@RequiredArgsConstructor
public class PharmacyController {

    private final PharmacyService pharmacyService;

    @PostMapping("/medications")
    @PreAuthorize("hasAnyRole('ADMIN', 'PHARMACIST')")
    public ResponseEntity<ApiResponse<MedicationResponse>> createMedication(
            @Valid @RequestBody MedicationRequest request) {
        MedicationResponse response = pharmacyService.createMedication(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Medication created successfully", response));
    }

    @GetMapping("/medications")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'PHARMACIST')")
    public ResponseEntity<ApiResponse<List<MedicationResponse>>> getAllMedications() {
        List<MedicationResponse> response = pharmacyService.getAllMedications();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/medications/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'PHARMACIST')")
    public ResponseEntity<ApiResponse<MedicationResponse>> getMedicationById(@PathVariable UUID id) {
        MedicationResponse response = pharmacyService.getMedicationById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PutMapping("/medications/{id}/stock")
    @PreAuthorize("hasAnyRole('ADMIN', 'PHARMACIST')")
    public ResponseEntity<ApiResponse<MedicationResponse>> updateStock(
            @PathVariable UUID id,
            @RequestParam Integer newStock) {
        MedicationResponse response = pharmacyService.updateStock(id, newStock);
        return ResponseEntity.ok(ApiResponse.success("Stock updated successfully", response));
    }

    @GetMapping("/medications/low-stock")
    @PreAuthorize("hasAnyRole('ADMIN', 'PHARMACIST')")
    public ResponseEntity<ApiResponse<List<MedicationResponse>>> checkLowStock() {
        List<MedicationResponse> response = pharmacyService.checkLowStock();
        return ResponseEntity.ok(ApiResponse.success(response));
    }
}
