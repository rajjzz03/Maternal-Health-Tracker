package com.example.demo.service;

import com.example.demo.model.HealthMetrics;
import com.example.demo.model.MedicineReminder;
import com.example.demo.repository.HealthRepository;
import com.example.demo.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class HealthService {

    @Autowired
    private HealthRepository repository;
    @Autowired
    private MedicineRepository medicineRepository;

    // HealthService.java-la intha method sethuko
    public HealthMetrics loginPatient(String name, String patientId) {
        // Database-la indha ID irukka-nu check pannu
        return repository.findByPatientId(patientId)
                .filter(p -> p.getPatientName().equalsIgnoreCase(name))
                .orElseThrow(() -> new RuntimeException("Patient not found with this ID and Name"));
    }

    public HealthMetrics registerNewPatient(String name) {
        HealthMetrics patient = new HealthMetrics();
        patient.setPatientName(name);
        String uniqueId = "PAT" + (1000 + new Random().nextInt(9000));
        patient.setPatientId(uniqueId);
        patient.setStatus("NORMAL");
        patient.setTimestamp(LocalDateTime.now());
        return repository.save(patient);
    }

    public List<HealthMetrics> getAllRegisteredPatients() {
        List<HealthMetrics> allData = repository.findAll();
        return allData.stream()
                .collect(Collectors.toMap(HealthMetrics::getPatientId, p -> p, (p1, p2) -> p1))
                .values().stream().toList();
    }

    public HealthMetrics saveHealthData(HealthMetrics metrics) {
        metrics.setTimestamp(LocalDateTime.now());

        // 🚀 STEP 1: ESP32-la irundhu vara Fall Detection status-ah check paṇṟōm
        boolean fall = (metrics.getIsFallDetected() != null) ? metrics.getIsFallDetected() : false;

        // 🚀 STEP 2: Logic-ah simplify paṇṇiṭṭōm (Normal or Emergency only)
        // WARNING status-ah remove paṇṇiyāchu.
        String currentStatus = "NORMAL";

        if (fall) {
            currentStatus = "EMERGENCY"; // ESP32 '1' nu anuppunā kanippā EMERGENCY
        } else {
            currentStatus = "NORMAL";
        }

        metrics.setStatus(currentStatus);

        // 🚀 STEP 3: MySQL Workbench history-la save paṇṟōm
        return repository.save(metrics);
    }

    public List<HealthMetrics> getPatientHistory(String patientId) {
        return repository.findByPatientIdOrderByTimestampDesc(patientId);
    }

    public HealthMetrics getLatestByPatient(String patientId) {
        return repository.findTopByPatientIdOrderByTimestampDesc(patientId).orElse(null);
    }
    // --- SAVE MEDICINE ---
    public MedicineReminder saveMedicine(MedicineReminder reminder) {
        return medicineRepository.save(reminder);
    }

    public List<MedicineReminder> getPatientReminders(String patientId) {
        return medicineRepository.findByPatientId(patientId);
    }
}