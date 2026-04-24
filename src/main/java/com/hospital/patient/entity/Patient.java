package com.hospital.patient.entity;

import com.hospital.common.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "patients", indexes = {
        @Index(name = "idx_mrn", columnList = "mrn", unique = true),
        @Index(name = "idx_email", columnList = "email"),
        @Index(name = "idx_phone", columnList = "phone_number")
})
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class Patient extends BaseEntity {

    @Column(nullable = false, unique = true)
    private String mrn;

    @Column(nullable = false)
    private String firstName;

    private String middleName;

    @Column(nullable = false)
    private String lastName;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Column(nullable = false)
    private String email;

    private String phoneNumber;

    private String address;

    private String city;

    private String state;

    private String zipCode;

    private String country;

    @Column(name = "blood_type")
    private String bloodType;

    private double height;

    private double weight;

    private String emergencyContactName;

    private String emergencyContactPhone;

    private String emergencyContactRelation;

    @Column(columnDefinition = "TEXT")
    private String allergies;

    @Column(columnDefinition = "TEXT")
    private String chronicConditions;

    @Column(columnDefinition = "TEXT")
    private String medicalHistory;

    private String insuranceProvider;

    private String insurancePolicyNumber;

    private String insuranceGroupNumber;

    private LocalDate insuranceExpiryDate;

    @OneToOne
    @JoinColumn(name = "user_id")
    private com.hospital.user.entity.User user;

    @Getter
    @AllArgsConstructor
    public enum Gender {
        MALE("Male"),
        FEMALE("Female"),
        OTHER("Other");

        private final String value;
    }

    private static int sequence = 0;

    public static String generateMRN() {
        synchronized (Patient.class) {
            sequence++;
            return String.format("MRN%06d", sequence);
        }
    }
}