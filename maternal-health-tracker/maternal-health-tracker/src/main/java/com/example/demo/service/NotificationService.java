package com.example.demo.service;

import com.example.demo.model.Notification;
import com.example.demo.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository repository;

    // Pudhu notification-ah save panna
    public Notification createNotification(String pid, String name, String msg, String type) {
        Notification note = new Notification();
        note.setPatientId(pid);      // note.patientId nu access panna koodathu
        note.setPatientName(name);
        note.setMessage(msg);
        note.setType(type);
        note.setTimestamp(LocalDateTime.now());
        note.setIsRead(false);
        return repository.save(note);
    }

    public List<Notification> getAllNotifications() {
        return repository.findTop10ByOrderByTimestampDesc();
    }

    public void markAsRead(Long id) {
        repository.findById(id).ifPresent(n -> {
            n.setIsRead(true);
            repository.save(n);
        });
    }
}