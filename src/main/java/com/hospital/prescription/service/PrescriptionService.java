package com.hospital.prescription.service;

import com.hospital.doctor.entity.Doctor;
import com.hospital.doctor.repository.DoctorRepository;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.medicalrecord.entity.MedicalRecord;
import com.hospital.medicalrecord.repository.MedicalRecordRepository;
import com.hospital.patient.entity.Patient;
import com.hospital.patient.repository.PatientRepository;
import com.hospital.prescription.dto.PrescriptionRequest;
import com.hospital.prescription.dto.PrescriptionResponse;
import com.hospital.prescription.entity.Prescription;
import com.hospital.prescription.mapper.PrescriptionMapper;
import com.hospital.prescription.repository.PrescriptionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final PrescriptionMapper prescriptionMapper;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    @Transactional
    public PrescriptionResponse createPrescription(PrescriptionRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        Prescription prescription = prescriptionMapper.toEntity(request);
        prescription.setPatient(patient);
        prescription.setDoctor(doctor);
        prescription.setStatus(Prescription.Status.ACTIVE);

        if (request.getMedicalRecordId() != null) {
            MedicalRecord record = medicalRecordRepository.findById(request.getMedicalRecordId())
                    .orElseThrow(() -> new ResourceNotFoundException("Medical record not found"));
            prescription.setMedicalRecord(record);
        }

        if (request.getStartDate() == null) {
            prescription.setStartDate(LocalDate.now());
        }

        prescription = prescriptionRepository.save(prescription);
        log.info("Prescription created: {}", prescription.getId());
        return prescriptionMapper.toResponse(prescription);
    }

    public List<PrescriptionResponse> getPrescriptionsByPatient(UUID patientId) {
        return prescriptionRepository.findByPatientId(patientId).stream()
                .map(prescriptionMapper::toResponse)
                .collect(Collectors.toList());
    }

    public PrescriptionResponse getPrescriptionById(UUID id) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found"));
        return prescriptionMapper.toResponse(prescription);
    }

    @Transactional
    public PrescriptionResponse updatePrescriptionStatus(UUID id, Prescription.Status status) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription not found"));
        prescription.setStatus(status);
        prescription = prescriptionRepository.save(prescription);
        log.info("Prescription status updated: {}", id);
        return prescriptionMapper.toResponse(prescription);
    }
}