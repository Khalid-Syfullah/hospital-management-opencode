package com.hospital.pharmacy.repository;

import com.hospital.pharmacy.entity.DispensingRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DispensingRecordRepository extends JpaRepository<DispensingRecord, UUID> {

    List<DispensingRecord> findByPrescriptionId(UUID prescriptionId);
}
