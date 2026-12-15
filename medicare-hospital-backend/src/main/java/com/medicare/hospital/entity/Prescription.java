
package com.medicare.hospital.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "_prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "prescription_id")
    private Long prescriptionId;

    @NotNull
    @Column(name = "medical_record_id", nullable = false)
    private Long medicalRecordId;

    @NotNull
    @Column(name = "doctor_id", nullable = false)
    private Long doctorId;

    @Column(name = "prescribed_at", updatable = false)
    private LocalDateTime prescribedAt;

    @NotBlank
    @Column(name = "instructions", nullable = false, columnDefinition = "TEXT")
    private String instructions;

    @PrePersist
    protected void onCreate() {
        if (prescribedAt == null) {
            prescribedAt = LocalDateTime.now();
        }
    }

    public Long getPrescriptionId() {
        return prescriptionId;
    }

    public void setPrescriptionId(Long prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public Long getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setMedicalRecordId(Long medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDateTime getPrescribedAt() {
        return prescribedAt;
    }

    public void setPrescribedAt(LocalDateTime prescribedAt) {
        this.prescribedAt = prescribedAt;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }
}
