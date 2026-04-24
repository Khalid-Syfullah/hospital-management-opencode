package com.hospital.ward.repository;

import com.hospital.ward.entity.Bed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BedRepository extends JpaRepository<Bed, UUID> {

    List<Bed> findByWardId(UUID wardId);

    List<Bed> findByStatus(Bed.Status status);

    Optional<Bed> findByBedNumberAndWardId(String bedNumber, UUID wardId);
}
