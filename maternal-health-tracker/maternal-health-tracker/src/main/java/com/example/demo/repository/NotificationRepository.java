package com.example.demo.repository;

import com.example.demo.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    // Latest notifications-ah order panni fetch panna
    List<Notification> findTop10ByOrderByTimestampDesc();

    // Read pannadha notifications-ah mattum fetch panna
    List<Notification> findByIsReadFalseOrderByTimestampDesc();
}