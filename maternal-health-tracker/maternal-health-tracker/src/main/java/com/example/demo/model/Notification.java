package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientId;
    private String patientName;
    private String message;     // Example: "Fall Detected at Location"
    private String type;        // CALL, FALL, APPOINTMENT
    private Boolean isRead = false;
    private LocalDateTime timestamp;
}