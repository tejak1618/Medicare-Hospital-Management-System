package com.medicare.hospital.repository;
import com.medicare.hospital.entity.Appointment; import org.springframework.data.jpa.repository.JpaRepository;
public interface AppointmentRepository extends JpaRepository<Appointment,Long> {}
