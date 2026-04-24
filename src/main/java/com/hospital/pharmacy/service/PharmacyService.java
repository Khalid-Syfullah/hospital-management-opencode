package com.hospital.pharmacy.service;

import com.hospital.exception.BadRequestException;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.pharmacy.dto.MedicationRequest;
import com.hospital.pharmacy.dto.MedicationResponse;
import com.hospital.pharmacy.entity.Medication;
import com.hospital.pharmacy.mapper.PharmacyMapper;
import com.hospital.pharmacy.repository.PharmacyRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class PharmacyService {

    private final PharmacyRepository pharmacyRepository;
    private final PharmacyMapper pharmacyMapper;

    @Transactional
    public MedicationResponse createMedication(MedicationRequest request) {
        if (pharmacyRepository.findByName(request.getName()).stream()
                .anyMatch(m -> m.getName().equalsIgnoreCase(request.getName()))) {
            throw new BadRequestException("Medication with this name already exists");
        }

        Medication medication = pharmacyMapper.toEntity(request);
        
        if (request.getCurrentStock() != null) {
            medication.setCurrentStock(request.getCurrentStock());
        } else {
            medication.setCurrentStock(0);
        }
        
        if (request.getMinimumStock() != null) {
            medication.setMinimumStock(request.getMinimumStock());
        } else {
            medication.setMinimumStock(10);
        }

        medication = pharmacyRepository.save(medication);
        log.info("Medication created: {}", medication.getName());
        return pharmacyMapper.toResponse(medication);
    }

    public List<MedicationResponse> getAllMedications() {
        return pharmacyRepository.findAll().stream()
                .map(pharmacyMapper::toResponse)
                .collect(Collectors.toList());
    }

    public MedicationResponse getMedicationById(UUID id) {
        Medication medication = pharmacyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found"));
        return pharmacyMapper.toResponse(medication);
    }

    public Medication getMedicationEntityById(UUID id) {
        return pharmacyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found"));
    }

    @Transactional
    public MedicationResponse updateStock(UUID id, Integer newStock) {
        Medication medication = pharmacyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found"));
        
        medication.setCurrentStock(newStock);
        medication = pharmacyRepository.save(medication);
        log.info("Stock updated for medication {}: {}", medication.getName(), newStock);
        return pharmacyMapper.toResponse(medication);
    }

    public List<MedicationResponse> checkLowStock() {
        return pharmacyRepository.findByLowStock().stream()
                .map(pharmacyMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public MedicationResponse updateMedication(UUID id, MedicationRequest request) {
        Medication medication = pharmacyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found"));

        medication.setName(request.getName());
        medication.setGenericName(request.getGenericName());
        medication.setBrandName(request.getBrandName());
        medication.setCategory(request.getCategory());
        medication.setDescription(request.getDescription());
        medication.setManufacturer(request.getManufacturer());
        medication.setUnit(request.getUnit());
        medication.setUnitPrice(request.getUnitPrice());
        medication.setExpiryDate(request.getExpiryDate());
        medication.setRequiresPrescription(request.getRequiresPrescription() != null 
                ? request.getRequiresPrescription() 
                : false);

        if (request.getMinimumStock() != null) {
            medication.setMinimumStock(request.getMinimumStock());
        }

        medication = pharmacyRepository.save(medication);
        log.info("Medication updated: {}", medication.getName());
        return pharmacyMapper.toResponse(medication);
    }
}
