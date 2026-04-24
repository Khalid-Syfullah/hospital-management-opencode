package com.hospital.appointment.repository;

import com.hospital.appointment.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {

    @Query("SELECT a FROM Appointment a WHERE a.patient.id = :patientId ORDER BY a.appointmentDate DESC")
    List<Appointment> findByPatientId(UUID patientId);

    @Query("SELECT a FROM Appointment a WHERE a.doctor.id = :doctorId AND a.appointmentDate >= :fromDate ORDER BY a.appointmentDate")
    List<Appointment> findByDoctorAndDateRange(UUID doctorId, LocalDateTime fromDate);

    @Query("SELECT a FROM Appointment a WHERE a.doctor.id = :doctorId AND a.appointmentDate BETWEEN :start AND :end")
    List<Appointment> findByDoctorAndTimeSlot(UUID doctorId, LocalDateTime start, LocalDateTime end);

    Optional<Appointment> findByIdempotencyKey(String idempotencyKey);

    @Query("SELECT a FROM Appointment a WHERE a.doctor.id = :doctorId AND a.status = :status AND a.appointmentDate >= :fromDate")
    List<Appointment> findByDoctorAndStatus(UUID doctorId, Appointment.Status status, LocalDateTime fromDate);
}