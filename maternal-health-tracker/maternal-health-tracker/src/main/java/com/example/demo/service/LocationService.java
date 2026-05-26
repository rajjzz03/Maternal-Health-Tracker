package com.example.demo.service;

import com.example.demo.model.PatientLocation;
import com.example.demo.repository.LocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class LocationService {

    @Autowired
    private LocationRepository repository;

    public void saveLocation(String pid, Double lat, Double lon) {
        PatientLocation loc = new PatientLocation();
        loc.setPatientId(pid);
        loc.setLatitude(lat);
        loc.setLongitude(lon);
        loc.setTimestamp(LocalDateTime.now());
        repository.save(loc);
    }

    public PatientLocation getLatestLocation(String pid) {
        return repository.findTopByPatientIdOrderByTimestampDesc(pid).orElse(null);
    }
}