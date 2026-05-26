package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "health_metrics")
public class HealthMetrics {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientId;    // System generated unique ID
    private String patientName;
    private Integer heartRate;
    private Integer spo2;
    private Integer steps;
    private Double temperature;
    private String bloodPressure; // Regression Algorithm output
    private String stressLevel;   // HRV Analysis output
    private Boolean isFallDetected; // Threshold Based logic
    private String status;         // NORMAL, WARNING, EMERGENCY
    private LocalDateTime timestamp;
}