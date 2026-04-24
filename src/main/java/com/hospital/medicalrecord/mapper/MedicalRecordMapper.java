package com.hospital.medicalrecord.mapper;

import com.hospital.medicalrecord.dto.MedicalRecordRequest;
import com.hospital.medicalrecord.dto.MedicalRecordResponse;
import com.hospital.medicalrecord.entity.MedicalRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MedicalRecordMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "patient", ignore = true)
    @Mapping(target = "doctor", ignore = true)
    MedicalRecord toEntity(MedicalRecordRequest request);

    MedicalRecordResponse toResponse(MedicalRecord record);
}