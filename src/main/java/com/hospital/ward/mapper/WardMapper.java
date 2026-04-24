package com.hospital.ward.mapper;

import com.hospital.ward.dto.WardRequest;
import com.hospital.ward.dto.WardResponse;
import com.hospital.ward.entity.Ward;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WardMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "beds", ignore = true)
    @Mapping(target = "totalBeds", ignore = true)
    Ward toEntity(WardRequest request);

    @Mapping(target = "bedCount", expression = "java(ward.getBeds() != null ? ward.getBeds().size() : 0)")
    WardResponse toResponse(Ward ward);
}
