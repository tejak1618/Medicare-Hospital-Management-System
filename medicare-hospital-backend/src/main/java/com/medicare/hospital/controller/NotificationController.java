package com.medicare.hospital.controller;
import com.medicare.hospital.entity.Notification; import com.medicare.hospital.repository.NotificationRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/notifications") @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST','ACCOUNTANT','PATIENT')")
public class NotificationController extends CrudController<Notification> {public NotificationController(NotificationRepository r){super(r);}}
