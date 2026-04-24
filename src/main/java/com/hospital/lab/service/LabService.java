package com.hospital.lab.service;

import com.hospital.doctor.entity.Doctor;
import com.hospital.doctor.repository.DoctorRepository;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.lab.dto.LabOrderRequest;
import com.hospital.lab.dto.LabOrderResponse;
import com.hospital.lab.entity.LabOrder;
import com.hospital.lab.mapper.LabOrderMapper;
import com.hospital.lab.repository.LabOrderRepository;
import com.hospital.patient.entity.Patient;
import com.hospital.patient.repository.PatientRepository;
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
public class LabService {

    private final LabOrderRepository labOrderRepository;
    private final LabOrderMapper labOrderMapper;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public LabOrderResponse createLabOrder(LabOrderRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        LabOrder order = labOrderMapper.toEntity(request);
        order.setPatient(patient);
        order.setDoctor(doctor);
        order.setStatus(LabOrder.Status.REQUESTED);

        order = labOrderRepository.save(order);
        log.info("Lab order created: {}", order.getId());
        return labOrderMapper.toResponse(order);
    }

    public LabOrderResponse getLabOrderById(UUID id) {
        LabOrder order = labOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lab order not found"));
        return labOrderMapper.toResponse(order);
    }

    public List<LabOrderResponse> getLabOrdersByPatient(UUID patientId) {
        return labOrderRepository.findByPatientId(patientId).stream()
                .map(labOrderMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public LabOrderResponse updateLabOrderStatus(UUID id, String status, String result, String resultNotes) {
        LabOrder order = labOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lab order not found"));

        LabOrder.Status newStatus = LabOrder.Status.valueOf(status);
        order.setStatus(newStatus);

        if (result != null) {
            order.setResult(result);
        }
        if (resultNotes != null) {
            order.setResultNotes(resultNotes);
        }

        order = labOrderRepository.save(order);
        log.info("Lab order status updated: {} to {}", order.getId(), newStatus);
        return labOrderMapper.toResponse(order);
    }

    public LabOrder getLabOrderEntityById(UUID id) {
        return labOrderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lab order not found"));
    }
}
