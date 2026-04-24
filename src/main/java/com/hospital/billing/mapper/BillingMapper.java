package com.hospital.billing.mapper;

import com.hospital.billing.dto.BillingInvoiceRequest;
import com.hospital.billing.dto.BillingInvoiceResponse;
import com.hospital.billing.dto.BillingItemRequest;
import com.hospital.billing.dto.BillingItemResponse;
import com.hospital.billing.entity.BillingInvoice;
import com.hospital.billing.entity.BillingItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface BillingMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "patient", ignore = true)
    @Mapping(target = "invoiceNumber", ignore = true)
    @Mapping(target = "invoiceDate", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "paidAmount", ignore = true)
    @Mapping(target = "items", ignore = true)
    @Mapping(target = "version", ignore = true)
    @Mapping(target = "idempotencyKey", ignore = true)
    BillingInvoice toEntity(BillingInvoiceRequest request);

    default BillingItem toItemEntity(BillingItemRequest request, BillingInvoice invoice) {
        if (request == null) {
            return null;
        }
        BigDecimal quantity = request.getQuantity() != null ? request.getQuantity() : BigDecimal.ONE;
        BigDecimal amount = quantity.multiply(request.getUnitPrice());

        return BillingItem.builder()
                .invoice(invoice)
                .description(request.getDescription())
                .category(request.getCategory())
                .quantity(quantity)
                .unitPrice(request.getUnitPrice())
                .amount(amount)
                .build();
    }

    default List<BillingItem> toItemEntities(List<BillingItemRequest> requests, BillingInvoice invoice) {
        if (requests == null) {
            return new ArrayList<>();
        }
        List<BillingItem> items = new ArrayList<>();
        for (BillingItemRequest request : requests) {
            items.add(toItemEntity(request, invoice));
        }
        return items;
    }

    @Mapping(target = "patientId", source = "patient.id")
    @Mapping(target = "patientName", expression = "java(getPatientName(invoice))")
    @Mapping(target = "patientMrn", expression = "java(invoice.getPatient().getMrn())")
    @Mapping(target = "items", source = "items")
    BillingInvoiceResponse toResponse(BillingInvoice invoice);

    default BillingItemResponse toItemResponse(BillingItem item) {
        if (item == null) {
            return null;
        }
        return BillingItemResponse.builder()
                .id(item.getId())
                .description(item.getDescription())
                .category(item.getCategory())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .amount(item.getAmount())
                .build();
    }

    default List<BillingItemResponse> toItemResponses(List<BillingItem> items) {
        if (items == null) {
            return new ArrayList<>();
        }
        List<BillingItemResponse> responses = new ArrayList<>();
        for (BillingItem item : items) {
            responses.add(toItemResponse(item));
        }
        return responses;
    }

    default String getPatientName(BillingInvoice invoice) {
        if (invoice == null || invoice.getPatient() == null) {
            return null;
        }
        return invoice.getPatient().getFirstName() + " " + invoice.getPatient().getLastName();
    }
}
