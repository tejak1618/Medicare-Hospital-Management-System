package com.medicare.hospital.repository;
import com.medicare.hospital.entity.Invoice; import org.springframework.data.jpa.repository.JpaRepository;
public interface InvoiceRepository extends JpaRepository<Invoice,Long> {}
