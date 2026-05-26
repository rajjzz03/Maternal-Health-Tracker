package com.example.demo.controller;

import com.example.demo.model.Appointment;
import com.example.demo.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/health")
@CrossOrigin(origins = "*") // Mobile app matrum Web portal access panna
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    // Web Portal moolama appointment set panna
    @PostMapping("/appointments/add")
    public ResponseEntity<Appointment> createAppointment(@RequestBody Appointment appointment) {
        return ResponseEntity.ok(appointmentService.saveAppointment(appointment));
    }

    // Mobile App moolama appointment fetch panna
    @GetMapping("/appointments/{patientId}")
    public ResponseEntity<Appointment> getAppointment(@PathVariable String patientId) {
        Appointment appt = appointmentService.getLatestAppointment(patientId);
        if (appt != null) {
            return ResponseEntity.ok(appt);
        }
        return ResponseEntity.notFound().build();
    }
}