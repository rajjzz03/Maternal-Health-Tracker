package com.example.demo.dto;

import lombok.Data;

@Data
public class HealthDataRequest {
    private String patientId;
    private String patientName;
    private Integer heartRate;
    private Integer spo2;
    private Integer steps;
    private Double temperature;
    private String bloodPressure;
    private String stressLevel;
    private Boolean isFallDetected;
}