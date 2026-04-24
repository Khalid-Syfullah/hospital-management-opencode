package com.hospital.audit.mapper;

import com.hospital.audit.dto.AuditLogResponse;
import com.hospital.audit.entity.AuditLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AuditLogMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "entityType", source = "entityType")
    @Mapping(target = "entityId", source = "entityId")
    @Mapping(target = "action", source = "action")
    @Mapping(target = "changedFields", source = "changedFields")
    @Mapping(target = "oldValues", source = "oldValues")
    @Mapping(target = "newValues", source = "newValues")
    @Mapping(target = "actor", source = "actor")
    @Mapping(target = "ipAddress", source = "ipAddress")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "updatedAt", source = "updatedAt")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "updatedBy", source = "updatedBy")
    AuditLogResponse toResponse(AuditLog auditLog);

    List<AuditLogResponse> toResponseList(List<AuditLog> auditLogs);
}
