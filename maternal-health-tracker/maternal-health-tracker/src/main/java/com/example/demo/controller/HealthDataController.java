package com.example.demo.controller;

import com.example.demo.dto.HealthDataRequest;
import com.example.demo.model.HealthMetrics;
import com.example.demo.model.MedicineReminder;
import com.example.demo.service.HealthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/health")
@CrossOrigin(origins = "*")
public class HealthDataController {

    @Autowired
    private HealthService service;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String name, @RequestParam String patientId) {
        try {
            return ResponseEntity.ok(service.loginPatient(name, patientId));
        } catch (Exception e) {
            return ResponseEntity.status(404).body("Invalid Patient Name or ID");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<HealthMetrics> register(@RequestParam String name) {
        return ResponseEntity.ok(service.registerNewPatient(name));
    }

    // PUDHU API: Web portal sidebar-kaga
    @GetMapping("/all-patients")
    public ResponseEntity<List<HealthMetrics>> getAllPatients() {
        return ResponseEntity.ok(service.getAllRegisteredPatients());
    }

    @PostMapping("/update")
    public ResponseEntity<HealthMetrics> updateHealth(@RequestBody HealthDataRequest request) {
        HealthMetrics metrics = new HealthMetrics();
        metrics.setPatientId(request.getPatientId());
        metrics.setPatientName(request.getPatientName());
        metrics.setHeartRate(request.getHeartRate());
        metrics.setSpo2(request.getSpo2());
        metrics.setSteps(request.getSteps());
        metrics.setTemperature(request.getTemperature());
        metrics.setBloodPressure(request.getBloodPressure());
        metrics.setStressLevel(request.getStressLevel());
        metrics.setIsFallDetected(request.getIsFallDetected());

        return ResponseEntity.ok(service.saveHealthData(metrics));
    }
    // --- MEDICINE ENDPOINTS ---
    @PostMapping("/reminders/add")
    public ResponseEntity<MedicineReminder> addReminder(@RequestBody MedicineReminder reminder) {
        return ResponseEntity.ok(service.saveMedicine(reminder));
    }

    @GetMapping("/reminders/{patientId}")
    public ResponseEntity<List<MedicineReminder>> getReminders(@PathVariable String patientId) {
        return ResponseEntity.ok(service.getPatientReminders(patientId));
    }

    @GetMapping("/latest/{patientId}")
    public ResponseEntity<HealthMetrics> getLatest(@PathVariable String patientId) {
        return ResponseEntity.ok(service.getLatestByPatient(patientId));
    }
}
