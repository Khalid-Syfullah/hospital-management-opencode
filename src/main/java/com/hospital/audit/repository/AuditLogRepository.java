package com.hospital.audit.repository;

import com.hospital.audit.entity.AuditLog;
import com.hospital.common.AuditAction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AuditLogRepository extends JpaRepository<AuditLog, UUID> {

    List<AuditLog> findByEntityType(String entityType);

    List<AuditLog> findByEntityId(String entityId);

    List<AuditLog> findByActor(String actor);

    List<AuditLog> findByAction(AuditAction action);

    List<AuditLog> findByCreatedAtBetween(LocalDateTime from, LocalDateTime to);

    List<AuditLog> findAllByOrderByCreatedAtDesc();
}
