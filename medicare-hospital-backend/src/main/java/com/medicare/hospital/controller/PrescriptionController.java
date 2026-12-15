package com.medicare.hospital.controller;
import com.medicare.hospital.entity.Prescription; import com.medicare.hospital.repository.PrescriptionRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/prescriptions") @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','PATIENT')")
public class PrescriptionController extends CrudController<Prescription> {public PrescriptionController(PrescriptionRepository r){super(r);}}
