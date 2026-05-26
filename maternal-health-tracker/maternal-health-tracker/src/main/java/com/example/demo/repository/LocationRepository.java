package com.example.demo.repository;

import com.example.demo.model.PatientLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface LocationRepository extends JpaRepository<PatientLocation, Long> {
    // Latest location-ah fetch panna indha query thevai
    Optional<PatientLocation> findTopByPatientIdOrderByTimestampDesc(String patientId);
}