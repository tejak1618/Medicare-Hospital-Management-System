package com.medicare.hospital.controller;
import com.medicare.hospital.entity.MedicalRecord; import com.medicare.hospital.repository.MedicalRecordRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/medical-records") @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','PATIENT')")
public class MedicalRecordController extends CrudController<MedicalRecord> {public MedicalRecordController(MedicalRecordRepository r){super(r);}}
