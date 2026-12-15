package com.medicare.hospital.repository;
import com.medicare.hospital.entity.Notification; import org.springframework.data.jpa.repository.JpaRepository;
public interface NotificationRepository extends JpaRepository<Notification,Long> {}
