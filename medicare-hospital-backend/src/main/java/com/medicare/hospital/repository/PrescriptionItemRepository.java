package com.medicare.hospital.repository;
import com.medicare.hospital.entity.PrescriptionItem; import org.springframework.data.jpa.repository.JpaRepository;
public interface PrescriptionItemRepository extends JpaRepository<PrescriptionItem,Long> {}
