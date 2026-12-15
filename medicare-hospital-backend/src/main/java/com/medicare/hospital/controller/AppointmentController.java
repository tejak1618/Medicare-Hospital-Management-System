package com.medicare.hospital.controller;
import com.medicare.hospital.entity.Appointment; import com.medicare.hospital.repository.AppointmentRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/appointments") @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST','PATIENT')")
public class AppointmentController extends CrudController<Appointment> {public AppointmentController(AppointmentRepository r){super(r);}}
