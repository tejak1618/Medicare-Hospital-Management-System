package com.medicare.hospital.repository;
import com.medicare.hospital.entity.Medicine; import org.springframework.data.jpa.repository.JpaRepository;
public interface MedicineRepository extends JpaRepository<Medicine,Long> {}
