package com.example.demo.repository;

import com.example.demo.model.MedicineReminder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedicineRepository extends JpaRepository<MedicineReminder, Long> {
    List<MedicineReminder> findByPatientId(String patientId);
}
