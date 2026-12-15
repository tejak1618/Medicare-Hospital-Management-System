package com.medicare.hospital.repository;
import com.medicare.hospital.entity.InvoiceItem; import org.springframework.data.jpa.repository.JpaRepository;
public interface InvoiceItemRepository extends JpaRepository<InvoiceItem,Long> {}
