package com.example.demo.repository;

import com.example.demo.model.HealthMetrics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface HealthRepository extends JpaRepository<HealthMetrics, Long> {
    // Latest entry of a specific patient
    Optional<HealthMetrics> findTopByPatientIdOrderByTimestampDesc(String patientId);

    // Full history of a specific patient for graphs
    List<HealthMetrics> findByPatientIdOrderByTimestampDesc(String patientId);
    Optional<HealthMetrics> findByPatientId(String patientId);
}