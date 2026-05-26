package com.example.demo.model; // Unga package name-ku maathikonga

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "appointments")
@Data // Lombok use panna getter/setter automatic-aa vandhidum
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientId;
    private String doctorName;
    private String appointmentDate;
    private String appointmentTime;
    private String status; // e.g., "SCHEDULED", "COMPLETED"
}