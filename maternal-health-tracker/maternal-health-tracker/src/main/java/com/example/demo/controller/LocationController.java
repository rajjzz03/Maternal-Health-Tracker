package com.example.demo.controller;

import com.example.demo.model.PatientLocation;
import com.example.demo.service.LocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/location")
@CrossOrigin(origins = "*") // Frontend (Mobile/Web) access-kkaga
public class LocationController {

    @Autowired
    private LocationService service;

    @PostMapping("/update")
    public void update(@RequestBody PatientLocation loc) {
        service.saveLocation(loc.getPatientId(), loc.getLatitude(), loc.getLongitude());
    }

    @GetMapping("/get/{pid}")
    public PatientLocation get(@PathVariable String pid) {
        return service.getLatestLocation(pid);
    }
}