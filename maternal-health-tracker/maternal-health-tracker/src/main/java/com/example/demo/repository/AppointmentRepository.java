package com.example.demo.repository;

import com.example.demo.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    // Latest appointment-ah mattum fetch panna intha query help pannum
    Appointment findTopByPatientIdOrderByIdDesc(String patientId);
}