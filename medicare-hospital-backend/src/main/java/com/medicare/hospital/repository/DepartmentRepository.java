package com.medicare.hospital.repository;
import com.medicare.hospital.entity.Department; import org.springframework.data.jpa.repository.JpaRepository;
public interface DepartmentRepository extends JpaRepository<Department,Long> {}
