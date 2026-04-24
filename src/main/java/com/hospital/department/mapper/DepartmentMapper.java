package com.hospital.department.mapper;

import com.hospital.department.dto.DepartmentRequest;
import com.hospital.department.dto.DepartmentResponse;
import com.hospital.department.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "headOfDepartment", ignore = true)
    @Mapping(target = "doctors", ignore = true)
    Department toEntity(DepartmentRequest request);

    DepartmentResponse toResponse(Department department);
}