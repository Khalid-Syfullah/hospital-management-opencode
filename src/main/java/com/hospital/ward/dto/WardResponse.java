package com.hospital.ward.dto;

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
public class WardResponse {
    private UUID id;
    private String name;
    private String type;
    private String location;
    private int totalBeds;
    private String description;
    private int bedCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
