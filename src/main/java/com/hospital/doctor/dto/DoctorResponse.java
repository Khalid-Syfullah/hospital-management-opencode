package com.hospital.doctor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DoctorResponse {
    private UUID id;
    private String firstName;
    private String middleName;
    private String lastName;
    private String licenseNumber;
    private LocalDateTime dateOfBirth;
    private String email;
    private String phoneNumber;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private String gender;
    private String specialization;
    private Integer yearsOfExperience;
    private String qualifications;
    private String biography;
    private String consultationFee;
    private Boolean available;
    private UUID departmentId;
    private String departmentName;
    private UUID userId;
    private LocalDateTime createdAt;
}