package com.medicare.hospital.controller;
import com.medicare.hospital.entity.LabReport; import com.medicare.hospital.repository.LabReportRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/lab-reports") @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','PATIENT')")
public class LabReportController extends CrudController<LabReport> {public LabReportController(LabReportRepository r){super(r);}}
