package com.hospital.department.dto;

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
public class DepartmentResponse {
    private UUID id;
    private String name;
    private String description;
    private String location;
    private String phoneNumber;
    private String email;
    private UUID headOfDepartmentId;
    private String headOfDepartmentName;
    private int doctorCount;
    private LocalDateTime createdAt;
}