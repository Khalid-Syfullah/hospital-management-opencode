package com.hospital.ward.entity;

import com.hospital.common.BaseEntity;
import com.hospital.patient.entity.Patient;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Entity
@Table(name = "beds", indexes = {
        @Index(name = "idx_bed_number", columnList = "bed_number"),
        @Index(name = "idx_status", columnList = "status")
})
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Bed extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "ward_id", nullable = false)
    private Ward ward;

    @Column(nullable = false)
    private String bedNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.AVAILABLE;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    private LocalDateTime admittedAt;

    private LocalDateTime dischargedAt;

    @Getter
    @AllArgsConstructor
    public enum Status {
        AVAILABLE("Available"),
        OCCUPIED("Occupied"),
        MAINTENANCE("Maintenance");

        private final String value;
    }
}