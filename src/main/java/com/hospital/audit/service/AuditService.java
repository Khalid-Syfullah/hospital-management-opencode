package com.hospital.audit.service;

import com.hospital.audit.dto.AuditLogResponse;
import com.hospital.audit.entity.AuditLog;
import com.hospital.audit.mapper.AuditLogMapper;
import com.hospital.audit.repository.AuditLogRepository;
import com.hospital.common.AuditAction;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditLogRepository auditLogRepository;
    private final AuditLogMapper auditLogMapper;

    @Transactional
    public AuditLogResponse logAction(String entityType, String entityId, AuditAction action,
                                       String oldValues, String newValues, String changedFields) {
        AuditLog auditLog = AuditLog.builder()
                .entityType(entityType)
                .entityId(entityId)
                .action(action)
                .oldValues(oldValues)
                .newValues(newValues)
                .changedFields(changedFields)
                .actor(getCurrentActor())
                .ipAddress(getCurrentIpAddress())
                .build();

        auditLog = auditLogRepository.save(auditLog);
        log.info("Audit log created: {} - {} - {} for entity {}:{}",
                action, entityType, entityId, auditLog.getId());

        return auditLogMapper.toResponse(auditLog);
    }

    @Transactional(readOnly = true)
    public List<AuditLogResponse> getAuditLogsByEntity(String entityType, String entityId) {
        List<AuditLog> auditLogs = auditLogRepository.findByEntityType(entityType);
        return auditLogs.stream()
                .filter(log -> log.getEntityId().equals(entityId))
                .map(auditLogMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AuditLogResponse> getAuditLogsByActor(String actor) {
        List<AuditLog> auditLogs = auditLogRepository.findByActor(actor);
        return auditLogMapper.toResponseList(auditLogs);
    }

    @Transactional(readOnly = true)
    public Page<AuditLogResponse> getAuditLogsByDateRange(LocalDateTime from, LocalDateTime to, Pageable pageable) {
        Page<AuditLog> auditLogs = auditLogRepository.findAll(pageable);
        return auditLogs.map(auditLogMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<AuditLogResponse> getAllAuditLogs(Pageable pageable) {
        Page<AuditLog> auditLogs = auditLogRepository.findAll(pageable);
        return auditLogs.map(auditLogMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public List<AuditLogResponse> getAuditLogsByDateRangeList(LocalDateTime from, LocalDateTime to) {
        List<AuditLog> auditLogs = auditLogRepository.findByCreatedAtBetween(from, to);
        return auditLogMapper.toResponseList(auditLogs);
    }

    private String getCurrentActor() {
        try {
            return org.springframework.security.core.context.SecurityContextHolder.getContext()
                    .getAuthentication() != null ?
                    org.springframework.security.core.context.SecurityContextHolder.getContext()
                            .getAuthentication().getName() : "system";
        } catch (Exception e) {
            return "system";
        }
    }

    private String getCurrentIpAddress() {
        try {
            org.springframework.security.web.authentication.WebAuthenticationDetails details =
                    (org.springframework.web.authentication.WebAuthenticationDetails)
                            org.springframework.security.core.context.SecurityContextHolder.getContext()
                                    .getAuthentication().getDetails();
            return details != null ? details.getRemoteAddress() : "unknown";
        } catch (Exception e) {
            return "unknown";
        }
    }
}
