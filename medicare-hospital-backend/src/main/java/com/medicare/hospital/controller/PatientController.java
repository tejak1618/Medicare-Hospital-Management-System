
package com.medicare.hospital.controller;

import com.medicare.hospital.entity.Patient;
import com.medicare.hospital.repository.PatientRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController extends CrudController<Patient> {

    public PatientController(PatientRepository repository) {
        super(repository);
    }

    // GET ALL PATIENTS
    @Override
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST', 'DOCTOR')")
    public List<Patient> all() {
        return super.all();
    }

    // GET PATIENT BY ID
    @Override
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST', 'DOCTOR')")
    public Patient one(@PathVariable("id") @NonNull Long id) {
        return super.one(id);
    }

    // CREATE PATIENT
    @Override
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST')")
    public ResponseEntity<Patient> create(
            @NonNull @RequestBody Patient patient) {
        return super.create(patient);
    }

    // UPDATE PATIENT
    @Override
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST')")
    public Patient update(
            @PathVariable("id") @NonNull Long id,
            @NonNull @RequestBody Patient patient) {
        return super.update(id, patient);
    }

    // DELETE PATIENT
    @Override
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(
            @PathVariable("id") @NonNull Long id) {
        return super.delete(id);
    }
}
