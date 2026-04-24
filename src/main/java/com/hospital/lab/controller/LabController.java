package com.hospital.lab.controller;

import com.hospital.common.ApiResponse;
import com.hospital.lab.dto.LabOrderRequest;
import com.hospital.lab.dto.LabOrderResponse;
import com.hospital.lab.service.LabService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/lab-orders")
@RequiredArgsConstructor
public class LabController {

    private final LabService labService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'LAB_TECHNICIAN')")
    public ResponseEntity<ApiResponse<LabOrderResponse>> createLabOrder(
            @Valid @RequestBody LabOrderRequest request) {
        LabOrderResponse response = labService.createLabOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Lab order created successfully", response));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'LAB_TECHNICIAN')")
    public ResponseEntity<ApiResponse<LabOrderResponse>> getLabOrderById(@PathVariable UUID id) {
        LabOrderResponse response = labService.getLabOrderById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'LAB_TECHNICIAN')")
    public ResponseEntity<ApiResponse<List<LabOrderResponse>>> getLabOrdersByPatient(
            @PathVariable UUID patientId) {
        List<LabOrderResponse> orders = labService.getLabOrdersByPatient(patientId);
        return ResponseEntity.ok(ApiResponse.success(orders));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'LAB_TECHNICIAN')")
    public ResponseEntity<ApiResponse<LabOrderResponse>> updateLabOrderStatus(
            @PathVariable UUID id,
            @RequestParam String status,
            @RequestParam(required = false) String result,
            @RequestParam(required = false) String resultNotes) {
        LabOrderResponse response = labService.updateLabOrderStatus(id, status, result, resultNotes);
        return ResponseEntity.ok(ApiResponse.success("Lab order status updated successfully", response));
    }
}
