package com.medicare.hospital.repository;
import com.medicare.hospital.entity.Prescription; import org.springframework.data.jpa.repository.JpaRepository;
public interface PrescriptionRepository extends JpaRepository<Prescription,Long> {}
