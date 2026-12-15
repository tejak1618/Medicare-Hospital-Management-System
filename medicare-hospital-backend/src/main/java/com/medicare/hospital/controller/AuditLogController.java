package com.medicare.hospital.controller;
import com.medicare.hospital.entity.AuditLog; import com.medicare.hospital.repository.AuditLogRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/audit-logs") @PreAuthorize("hasAnyRole('ADMIN')")
public class AuditLogController extends CrudController<AuditLog> {public AuditLogController(AuditLogRepository r){super(r);}}
