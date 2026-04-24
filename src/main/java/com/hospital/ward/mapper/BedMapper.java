package com.hospital.ward.mapper;

import com.hospital.patient.mapper.PatientMapper;
import com.hospital.ward.dto.BedRequest;
import com.hospital.ward.dto.BedResponse;
import com.hospital.ward.entity.Bed;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = PatientMapper.class)
public interface BedMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "ward", ignore = true)
    @Mapping(target = "patient", ignore = true)
    @Mapping(target = "admittedAt", ignore = true)
    @Mapping(target = "dischargedAt", ignore = true)
    Bed toEntity(BedRequest request);

    @Mapping(target = "wardId", source = "ward.id")
    @Mapping(target = "wardName", source = "ward.name")
    @Mapping(target = "patient", source = "patient")
    BedResponse toResponse(Bed bed);
}
