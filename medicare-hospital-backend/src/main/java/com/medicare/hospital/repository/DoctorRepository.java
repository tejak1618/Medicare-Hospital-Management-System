package com.medicare.hospital.repository;
import com.medicare.hospital.entity.Doctor; import org.springframework.data.jpa.repository.JpaRepository;
public interface DoctorRepository extends JpaRepository<Doctor,Long> {}
