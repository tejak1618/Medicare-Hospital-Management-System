package com.medicare.hospital.repository;
import com.medicare.hospital.entity.LabOrder; import org.springframework.data.jpa.repository.JpaRepository;
public interface LabOrderRepository extends JpaRepository<LabOrder,Long> {}
