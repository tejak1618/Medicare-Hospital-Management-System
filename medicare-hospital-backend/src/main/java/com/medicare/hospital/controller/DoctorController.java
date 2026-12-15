package com.medicare.hospital.controller;
import com.medicare.hospital.entity.Doctor; import com.medicare.hospital.repository.DoctorRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/doctors") @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST','PATIENT')")
public class DoctorController extends CrudController<Doctor> {public DoctorController(DoctorRepository r){super(r);}}
