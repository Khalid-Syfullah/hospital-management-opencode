package com.hospital.prescription.mapper;

import com.hospital.prescription.dto.PrescriptionRequest;
import com.hospital.prescription.dto.PrescriptionResponse;
import com.hospital.prescription.entity.Prescription;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PrescriptionMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "patient", ignore = true)
    @Mapping(target = "doctor", ignore = true)
    @Mapping(target = "medicalRecord", ignore = true)
    @Mapping(target = "status", ignore = true)
    Prescription toEntity(PrescriptionRequest request);

    PrescriptionResponse toResponse(Prescription prescription);
}