package com.medicare.hospital.controller;
import com.medicare.hospital.entity.InvoiceItem; import com.medicare.hospital.repository.InvoiceItemRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/invoice-items") @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT','PATIENT')")
public class InvoiceItemController extends CrudController<InvoiceItem> {public InvoiceItemController(InvoiceItemRepository r){super(r);}}
