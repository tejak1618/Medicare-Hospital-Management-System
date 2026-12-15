package com.medicare.hospital.controller;
import com.medicare.hospital.entity.Invoice; import com.medicare.hospital.repository.InvoiceRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/invoices") @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT','RECEPTIONIST','PATIENT')")
public class InvoiceController extends CrudController<Invoice> {public InvoiceController(InvoiceRepository r){super(r);}}
