package com.example.demo.controller;

import com.example.demo.model.Notification;
import com.example.demo.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/health/notifications")
@CrossOrigin(origins = "*") // Frontend connectivity-kkaga
public class NotificationController {

    @Autowired
    private NotificationService service;

    // Web Portal latest alerts-ah fetch panna use pannum
    @GetMapping("/latest")
    public List<Notification> getLatest() {
        return service.getAllNotifications();
    }

    // App-la irundhu manual-a call request anuppa
    @PostMapping("/add")
    public Notification addNotification(@RequestBody Notification note) {
        return service.createNotification(
                note.getPatientId(),
                note.getPatientName(),
                note.getMessage(),
                note.getType()
        );
    }

    @PutMapping("/read/{id}")
    public void markRead(@PathVariable Long id) {
        service.markAsRead(id);
    }
}