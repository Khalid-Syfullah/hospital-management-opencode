package com.hospital.billing.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BillingItemResponse {
    private UUID id;
    private String description;
    private String category;
    private BigDecimal quantity;
    private BigDecimal unitPrice;
    private BigDecimal amount;
}
