package com.hospital.ward.controller;

import com.hospital.common.ApiResponse;
import com.hospital.ward.dto.BedRequest;
import com.hospital.ward.dto.BedResponse;
import com.hospital.ward.dto.WardRequest;
import com.hospital.ward.dto.WardResponse;
import com.hospital.ward.service.WardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/wards")
@RequiredArgsConstructor
public class WardController {

    private final WardService wardService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<WardResponse>> createWard(
            @Valid @RequestBody WardRequest request) {
        WardResponse response = wardService.createWard(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Ward created successfully", response));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'NURSE')")
    public ResponseEntity<ApiResponse<List<WardResponse>>> getAllWards() {
        List<WardResponse> response = wardService.getAllWards();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'NURSE')")
    public ResponseEntity<ApiResponse<WardResponse>> getWardById(@PathVariable UUID id) {
        WardResponse response = wardService.getWardById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PostMapping("/{id}/beds")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<BedResponse>> createBed(
            @PathVariable UUID id,
            @Valid @RequestBody BedRequest request) {
        BedResponse response = wardService.createBed(id, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Bed created successfully", response));
    }

    @GetMapping("/{id}/beds")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'NURSE')")
    public ResponseEntity<ApiResponse<List<BedResponse>>> getBedsByWard(@PathVariable UUID id) {
        List<BedResponse> response = wardService.getBedsByWard(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PutMapping("/beds/{bedId}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'NURSE')")
    public ResponseEntity<ApiResponse<BedResponse>> updateBedStatus(
            @PathVariable UUID bedId,
            @RequestParam String status) {
        BedResponse response = wardService.updateBedStatus(bedId, status);
        return ResponseEntity.ok(ApiResponse.success("Bed status updated successfully", response));
    }
}
