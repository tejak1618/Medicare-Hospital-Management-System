package com.medicare.hospital.controller;
import com.medicare.hospital.entity.LabTest; import com.medicare.hospital.repository.LabTestRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/lab-tests") @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST')")
public class LabTestController extends CrudController<LabTest> {public LabTestController(LabTestRepository r){super(r);}}
