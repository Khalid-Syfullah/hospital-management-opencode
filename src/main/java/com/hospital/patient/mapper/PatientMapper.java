package com.hospital.patient.mapper;

import com.hospital.patient.dto.PatientRequest;
import com.hospital.patient.dto.PatientResponse;
import com.hospital.patient.entity.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PatientMapper {

    @Mapping(target = "mrn", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "gender", expression = "java(Patient.Gender.valueOf(request.getGender()))")
    Patient toEntity(PatientRequest request);

    PatientResponse toResponse(Patient patient);
}