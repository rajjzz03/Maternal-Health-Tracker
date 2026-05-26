package com.example.demo.controller;

import com.example.demo.service.NutritionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/health")
@CrossOrigin("*")
public class NutritionController {

    @Autowired
    private NutritionService nutritionService;

    @PostMapping("/recognize-food-text")
    public ResponseEntity<?> scanBarcode(@RequestBody Map<String, String> request) {
        String patientId = request.get("patientId");
        String barcode = request.get("foodName"); // Barcode number-ah foodName-nu anuppalaam

        if (patientId == null || barcode == null) {
            return ResponseEntity.badRequest().body("Missing patientId or Barcode");
        }

        return ResponseEntity.ok(nutritionService.getNutritionByBarcode(barcode, patientId));
    }
}