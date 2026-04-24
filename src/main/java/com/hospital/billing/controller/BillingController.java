package com.hospital.billing.controller;

import com.hospital.billing.dto.BillingInvoiceRequest;
import com.hospital.billing.dto.BillingInvoiceResponse;
import com.hospital.billing.entity.BillingInvoice;
import com.hospital.billing.service.BillingService;
import com.hospital.common.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/billing/invoices")
@RequiredArgsConstructor
public class BillingController {

    private final BillingService billingService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST')")
    public ResponseEntity<ApiResponse<BillingInvoiceResponse>> createInvoice(
            @Valid @RequestBody BillingInvoiceRequest request) {
        BillingInvoiceResponse response = billingService.createInvoice(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Invoice created successfully", response));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'RECEPTIONIST')")
    public ResponseEntity<ApiResponse<BillingInvoiceResponse>> getInvoiceById(@PathVariable UUID id) {
        BillingInvoiceResponse response = billingService.getInvoiceById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/patient/{patientId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'RECEPTIONIST')")
    public ResponseEntity<ApiResponse<List<BillingInvoiceResponse>>> getInvoicesByPatient(
            @PathVariable UUID patientId) {
        List<BillingInvoiceResponse> invoices = billingService.getInvoicesByPatient(patientId);
        return ResponseEntity.ok(ApiResponse.success(invoices));
    }

    @PutMapping("/{id}/pay")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST')")
    public ResponseEntity<ApiResponse<BillingInvoiceResponse>> updatePaymentStatus(
            @PathVariable UUID id,
            @RequestBody PaymentStatusRequest request) {
        BillingInvoiceResponse response = billingService.updatePaymentStatus(id, request.getStatus());
        return ResponseEntity.ok(ApiResponse.success("Payment status updated", response));
    }

    public static class PaymentStatusRequest {
        private BillingInvoice.Status status;

        public BillingInvoice.Status getStatus() {
            return status;
        }

        public void setStatus(BillingInvoice.Status status) {
            this.status = status;
        }
    }
}
