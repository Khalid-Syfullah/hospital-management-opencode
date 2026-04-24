package com.hospital.medicalrecord.service;

import com.hospital.doctor.entity.Doctor;
import com.hospital.doctor.repository.DoctorRepository;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.medicalrecord.dto.MedicalRecordRequest;
import com.hospital.medicalrecord.dto.MedicalRecordResponse;
import com.hospital.medicalrecord.entity.MedicalRecord;
import com.hospital.medicalrecord.mapper.MedicalRecordMapper;
import com.hospital.medicalrecord.repository.MedicalRecordRepository;
import com.hospital.patient.entity.Patient;
import com.hospital.patient.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final MedicalRecordMapper medicalRecordMapper;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public MedicalRecordResponse createMedicalRecord(MedicalRecordRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        MedicalRecord record = medicalRecordMapper.toEntity(request);
        record.setPatient(patient);
        record.setDoctor(doctor);
        record.setVisitDate(request.getVisitDate() != null ? request.getVisitDate() : LocalDateTime.now());

        record = medicalRecordRepository.save(record);
        log.info("Medical record created: {}", record.getId());
        return medicalRecordMapper.toResponse(record);
    }

    public MedicalRecordResponse getMedicalRecordById(UUID id) {
        MedicalRecord record = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medical record not found"));
        return medicalRecordMapper.toResponse(record);
    }

    public List<MedicalRecordResponse> getMedicalRecordsByPatient(UUID patientId) {
        return medicalRecordRepository.findByPatientIdOrderByVisitDateDesc(patientId).stream()
                .map(medicalRecordMapper::toResponse)
                .collect(Collectors.toList());
    }

    public MedicalRecord getMedicalRecordEntityById(UUID id) {
        return medicalRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medical record not found"));
    }
}