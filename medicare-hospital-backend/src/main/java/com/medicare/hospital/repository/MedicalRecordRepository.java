package com.medicare.hospital.repository;
import com.medicare.hospital.entity.MedicalRecord; import org.springframework.data.jpa.repository.JpaRepository;
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord,Long> {}
