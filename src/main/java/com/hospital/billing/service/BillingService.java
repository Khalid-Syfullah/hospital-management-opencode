package com.hospital.billing.service;

import com.hospital.billing.dto.BillingInvoiceRequest;
import com.hospital.billing.dto.BillingInvoiceResponse;
import com.hospital.billing.entity.BillingInvoice;
import com.hospital.billing.entity.BillingItem;
import com.hospital.billing.mapper.BillingMapper;
import com.hospital.billing.repository.BillingRepository;
import com.hospital.exception.BadRequestException;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.patient.entity.Patient;
import com.hospital.patient.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class BillingService {

    private final BillingRepository billingRepository;
    private final BillingMapper billingMapper;
    private final PatientRepository patientRepository;

    private static int invoiceSequence = 0;

    @Transactional
    public BillingInvoiceResponse createInvoice(BillingInvoiceRequest request) {
        // Handle idempotency
        if (request.getIdempotencyKey() != null && !request.getIdempotencyKey().isEmpty()) {
            BillingInvoice existing = billingRepository.findByIdempotencyKey(request.getIdempotencyKey())
                    .orElse(null);
            if (existing != null) {
                log.info("Returning existing invoice for idempotency key: {}", request.getIdempotencyKey());
                return billingMapper.toResponse(existing);
            }
        }

        // Validate patient
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        // Create invoice
        BillingInvoice invoice = billingMapper.toEntity(request);
        invoice.setPatient(patient);
        invoice.setInvoiceNumber(generateInvoiceNumber());
        invoice.setInvoiceDate(LocalDateTime.now());
        invoice.setStatus(BillingInvoice.Status.PENDING);
        invoice.setPaidAmount(BigDecimal.ZERO);

        if (request.getIdempotencyKey() != null && !request.getIdempotencyKey().isEmpty()) {
            invoice.setIdempotencyKey(request.getIdempotencyKey());
        }

        // Add items
        List<BillingItem> items = billingMapper.toItemEntities(request.getItems(), invoice);
        invoice.getItems().addAll(items);

        // Calculate total
        invoice.calculateTotal();

        invoice = billingRepository.save(invoice);
        log.info("Invoice created: {}", invoice.getId());
        return billingMapper.toResponse(invoice);
    }

    @Transactional(readOnly = true)
    public BillingInvoiceResponse getInvoiceById(UUID id) {
        BillingInvoice invoice = billingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found"));
        return billingMapper.toResponse(invoice);
    }

    @Transactional(readOnly = true)
    public List<BillingInvoiceResponse> getInvoicesByPatient(UUID patientId) {
        return billingRepository.findByPatientId(patientId).stream()
                .map(billingMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public BillingInvoiceResponse updatePaymentStatus(UUID id, BillingInvoice.Status status) {
        BillingInvoice invoice = billingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Invoice not found"));

        if (status == BillingInvoice.Status.PAID) {
            invoice.setStatus(BillingInvoice.Status.PAID);
            invoice.setPaidAmount(invoice.getTotalAmount());
            invoice.setPaymentMethod("ONLINE");
        } else if (status == BillingInvoice.Status.PARTIAL) {
            invoice.setStatus(BillingInvoice.Status.PARTIAL);
        } else if (status == BillingInvoice.Status.CANCELLED) {
            invoice.setStatus(BillingInvoice.Status.CANCELLED);
        } else {
            throw new BadRequestException("Invalid payment status update");
        }

        invoice = billingRepository.save(invoice);
        log.info("Invoice {} payment status updated to: {}", id, status);
        return billingMapper.toResponse(invoice);
    }

    @Transactional(readOnly = true)
    public List<BillingInvoiceResponse> getInvoicesByStatus(BillingInvoice.Status status) {
        return billingRepository.findByStatus(status).stream()
                .map(billingMapper::toResponse)
                .collect(Collectors.toList());
    }

    private String generateInvoiceNumber() {
        synchronized (BillingService.class) {
            invoiceSequence++;
            String datePart = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            return String.format("INV%s%05d", datePart, invoiceSequence);
        }
    }
}
