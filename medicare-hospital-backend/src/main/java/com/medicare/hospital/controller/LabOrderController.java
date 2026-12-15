package com.medicare.hospital.controller;
import com.medicare.hospital.entity.LabOrder; import com.medicare.hospital.repository.LabOrderRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/lab-orders") @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','PATIENT')")
public class LabOrderController extends CrudController<LabOrder> {public LabOrderController(LabOrderRepository r){super(r);}}
