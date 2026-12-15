package com.medicare.hospital.controller;
import com.medicare.hospital.entity.Payment; import com.medicare.hospital.repository.PaymentRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/payments") @PreAuthorize("hasAnyRole('ADMIN','ACCOUNTANT','PATIENT')")
public class PaymentController extends CrudController<Payment> {public PaymentController(PaymentRepository r){super(r);}}
