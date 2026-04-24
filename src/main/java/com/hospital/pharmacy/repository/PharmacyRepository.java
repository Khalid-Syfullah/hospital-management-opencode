package com.hospital.pharmacy.repository;

import com.hospital.pharmacy.entity.Medication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Repository
public interface PharmacyRepository extends JpaRepository<Medication, UUID> {

    List<Medication> findByName(String name);

    List<Medication> findByCategory(String category);

    @Query("SELECT m FROM Medication m WHERE m.currentStock < m.minimumStock")
    List<Medication> findByLowStock();

    @Query("SELECT m FROM Medication m WHERE m.expiryDate IS NOT NULL AND m.expiryDate <= :expiryDate")
    List<Medication> findByExpiringSoon(@Param("expiryDate") LocalDate expiryDate);
}
