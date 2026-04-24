package com.hospital.pharmacy.mapper;

import com.hospital.pharmacy.dto.MedicationRequest;
import com.hospital.pharmacy.dto.MedicationResponse;
import com.hospital.pharmacy.entity.Medication;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PharmacyMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "currentStock", ignore = true)
    @Mapping(target = "minimumStock", ignore = true)
    Medication toEntity(MedicationRequest request);

    MedicationResponse toResponse(Medication medication);
}
