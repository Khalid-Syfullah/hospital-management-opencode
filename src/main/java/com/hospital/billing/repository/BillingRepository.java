package com.hospital.billing.repository;

import com.hospital.billing.entity.BillingInvoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BillingRepository extends JpaRepository<BillingInvoice, UUID> {

    @Query("SELECT b FROM BillingInvoice b WHERE b.patient.id = :patientId ORDER BY b.invoiceDate DESC")
    List<BillingInvoice> findByPatientId(UUID patientId);

    @Query("SELECT b FROM BillingInvoice b WHERE b.status = :status ORDER BY b.invoiceDate DESC")
    List<BillingInvoice> findByStatus(BillingInvoice.Status status);

    Optional<BillingInvoice> findByInvoiceNumber(String invoiceNumber);

    Optional<BillingInvoice> findByIdempotencyKey(String idempotencyKey);
}
