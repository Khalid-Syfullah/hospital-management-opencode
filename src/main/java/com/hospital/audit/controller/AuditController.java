package com.hospital.audit.controller;

import com.hospital.audit.dto.AuditLogResponse;
import com.hospital.audit.service.AuditService;
import com.hospital.common.ApiResponse;
import com.hospital.common.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/audit-logs")
@RequiredArgsConstructor
public class AuditController {

    private final AuditService auditService;

    @GetMapping("/entity/{entityType}/{entityId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<AuditLogResponse>>> getAuditLogsByEntity(
            @PathVariable String entityType,
            @PathVariable String entityId) {
        List<AuditLogResponse> auditLogs = auditService.getAuditLogsByEntity(entityType, entityId);
        return ResponseEntity.ok(ApiResponse.success(auditLogs));
    }

    @GetMapping("/actor/{actor}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<AuditLogResponse>>> getAuditLogsByActor(
            @PathVariable String actor) {
        List<AuditLogResponse> auditLogs = auditService.getAuditLogsByActor(actor);
        return ResponseEntity.ok(ApiResponse.success(auditLogs));
    }

    @GetMapping("/date-range")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<AuditLogResponse>>> getAuditLogsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        List<AuditLogResponse> auditLogs = auditService.getAuditLogsByDateRangeList(from, to);
        return ResponseEntity.ok(ApiResponse.success(auditLogs));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PageResponse<AuditLogResponse>>> getAllAuditLogs(
            Pageable pageable) {
        Page<AuditLogResponse> page = auditService.getAllAuditLogs(pageable);
        return ResponseEntity.ok(ApiResponse.success(PageResponse.of(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements()
        )));
    }
}
