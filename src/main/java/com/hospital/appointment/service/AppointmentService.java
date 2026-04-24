package com.hospital.appointment.service;

import com.hospital.appointment.dto.AppointmentRequest;
import com.hospital.appointment.dto.AppointmentResponse;
import com.hospital.appointment.entity.Appointment;
import com.hospital.appointment.mapper.AppointmentMapper;
import com.hospital.appointment.repository.AppointmentRepository;
import com.hospital.doctor.entity.Doctor;
import com.hospital.doctor.repository.DoctorRepository;
import com.hospital.exception.BadRequestException;
import com.hospital.exception.ConflictException;
import com.hospital.exception.ResourceNotFoundException;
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
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final AppointmentMapper appointmentMapper;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public AppointmentResponse createAppointment(AppointmentRequest request) {
        if (request.getIdempotencyKey() != null) {
            Appointment existing = appointmentRepository.findByIdempotencyKey(request.getIdempotencyKey())
                    .orElse(null);
            if (existing != null) {
                log.info("Returning existing appointment for idempotency key: {}", request.getIdempotencyKey());
                return appointmentMapper.toResponse(existing);
            }
        }

        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));
        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        if (!doctor.isAvailable()) {
            throw new BadRequestException("Doctor is not available for appointments");
        }

        LocalDateTime appointmentEnd = request.getAppointmentDate()
                .plusMinutes(request.getDurationMinutes() != null ? request.getDurationMinutes() : 30);

        boolean hasConflict = checkConflict(doctor.getId(), request.getAppointmentDate(), appointmentEnd);
        if (hasConflict) {
            throw new ConflictException("Time slot is not available. Please choose another time.");
        }

        Appointment appointment = appointmentMapper.toEntity(request);
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setStatus(Appointment.Status.SCHEDULED);
        appointment.setDurationMinutes(request.getDurationMinutes() != null ? request.getDurationMinutes() : 30);

        if (request.getIdempotencyKey() != null) {
            appointment.setIdempotencyKey(request.getIdempotencyKey());
        }

        appointment = appointmentRepository.save(appointment);
        log.info("Appointment created: {}", appointment.getId());
        return appointmentMapper.toResponse(appointment);
    }

    public AppointmentResponse getAppointmentById(UUID id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));
        return appointmentMapper.toResponse(appointment);
    }

    public List<AppointmentResponse> getAppointmentsByPatient(UUID patientId) {
        return appointmentRepository.findByPatientId(patientId).stream()
                .map(appointmentMapper::toResponse)
                .collect(Collectors.toList());
    }

    public List<AppointmentResponse> getAppointmentsByDoctor(UUID doctorId, LocalDateTime fromDate) {
        return appointmentRepository.findByDoctorAndDateRange(doctorId, fromDate).stream()
                .map(appointmentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public AppointmentResponse confirmAppointment(UUID id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));

        if (appointment.getStatus() != Appointment.Status.SCHEDULED) {
            throw new BadRequestException("Only scheduled appointments can be confirmed");
        }

        appointment.setConfirmed(true);
        appointment.setConfirmedAt(LocalDateTime.now());
        appointment.setStatus(Appointment.Status.CONFIRMED);
        appointment = appointmentRepository.save(appointment);

        log.info("Appointment confirmed: {}", id);
        return appointmentMapper.toResponse(appointment);
    }

    @Transactional
    public AppointmentResponse rescheduleAppointment(UUID id, LocalDateTime newDate) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));

        if (appointment.getStatus() == Appointment.Status.COMPLETED ||
                appointment.getStatus() == Appointment.Status.CANCELLED) {
            throw new BadRequestException("Cannot reschedule completed or cancelled appointments");
        }

        LocalDateTime newEnd = newDate.plusMinutes(appointment.getDurationMinutes());
        boolean hasConflict = checkConflict(appointment.getDoctor().getId(), newDate, newEnd);
        if (hasConflict) {
            throw new ConflictException("New time slot is not available");
        }

        appointment.setAppointmentDate(newDate);
        appointment.setConfirmed(false);
        appointment.setConfirmedAt(null);
        appointment.setStatus(Appointment.Status.SCHEDULED);
        appointment = appointmentRepository.save(appointment);

        log.info("Appointment rescheduled: {}", id);
        return appointmentMapper.toResponse(appointment);
    }

    @Transactional
    public AppointmentResponse cancelAppointment(UUID id, String reason) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));

        if (appointment.getStatus() == Appointment.Status.COMPLETED ||
                appointment.getStatus() == Appointment.Status.CANCELLED) {
            throw new BadRequestException("Cannot cancel completed or already cancelled appointments");
        }

        appointment.setStatus(Appointment.Status.CANCELLED);
        appointment.setCancelledAt(LocalDateTime.now());
        appointment.setCancellationReason(reason);
        appointment = appointmentRepository.save(appointment);

        log.info("Appointment cancelled: {}", id);
        return appointmentMapper.toResponse(appointment);
    }

    public Appointment getAppointmentEntityById(UUID id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found"));
    }

    private boolean checkConflict(UUID doctorId, LocalDateTime start, LocalDateTime end) {
        List<Appointment> conflicting = appointmentRepository.findByDoctorAndTimeSlot(doctorId, start, end);
        return !conflicting.isEmpty();
    }
}