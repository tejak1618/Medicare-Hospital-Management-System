package com.medicare.hospital.repository;
import com.medicare.hospital.entity.DoctorSchedule; import org.springframework.data.jpa.repository.JpaRepository;
public interface DoctorScheduleRepository extends JpaRepository<DoctorSchedule,Long> {}
