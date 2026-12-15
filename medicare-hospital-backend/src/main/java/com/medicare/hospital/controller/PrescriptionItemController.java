package com.medicare.hospital.controller;
import com.medicare.hospital.entity.PrescriptionItem; import com.medicare.hospital.repository.PrescriptionItemRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/prescription-items") @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','PATIENT')")
public class PrescriptionItemController extends CrudController<PrescriptionItem> {public PrescriptionItemController(PrescriptionItemRepository r){super(r);}}
