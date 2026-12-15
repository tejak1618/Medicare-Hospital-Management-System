package com.medicare.hospital.controller;
import com.medicare.hospital.entity.Medicine; import com.medicare.hospital.repository.MedicineRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/medicines") @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','ACCOUNTANT')")
public class MedicineController extends CrudController<Medicine> {public MedicineController(MedicineRepository r){super(r);}}
