package com.medicare.hospital.controller;
import com.medicare.hospital.entity.DoctorSchedule; import com.medicare.hospital.repository.DoctorScheduleRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/doctor-schedules") @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST','PATIENT')")
public class DoctorScheduleController extends CrudController<DoctorSchedule> {public DoctorScheduleController(DoctorScheduleRepository r){super(r);}}
