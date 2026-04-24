package com.hospital.billing.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillingInvoiceRequest {

    @NotNull(message = "Patient ID is required")
    private UUID patientId;

    @Valid
    @NotNull(message = "Items are required")
    private List<BillingItemRequest> items;

    private String idempotencyKey;
}
