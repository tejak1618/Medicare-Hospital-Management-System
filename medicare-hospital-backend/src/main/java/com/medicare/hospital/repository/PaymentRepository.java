package com.medicare.hospital.repository;
import com.medicare.hospital.entity.Payment; import org.springframework.data.jpa.repository.JpaRepository;
public interface PaymentRepository extends JpaRepository<Payment,Long> {}
