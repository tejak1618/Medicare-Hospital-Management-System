package com.medicare.hospital.controller;
import com.medicare.hospital.entity.Department; import com.medicare.hospital.repository.DepartmentRepository; import org.springframework.web.bind.annotation.*; import org.springframework.security.access.prepost.PreAuthorize;
@RestController @RequestMapping("/api/departments") @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','RECEPTIONIST')")
public class DepartmentController extends CrudController<Department> {public DepartmentController(DepartmentRepository r){super(r);}}
