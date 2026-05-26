package com.example.demo.service;

import com.example.demo.model.NutritionData;
import com.example.demo.repository.NutritionRepository;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDateTime;

@Service
public class NutritionService {
    @Autowired
    private NutritionRepository repository;

    private final String BARCODE_URL = "https://world.openfoodfacts.org/api/v2/product/%s.json";

    public String getNutritionByBarcode(String barcode, String patientId) {
        RestTemplate restTemplate = new RestTemplate();
        try {
            // ✅ API v2 URL: Idhu romba fast-aa irukkum
            String url = "https://world.openfoodfacts.org/api/v2/product/" + barcode + ".json";
            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);

            JSONObject json = new JSONObject(response.getBody());
            if (json.has("status") && json.getInt("status") == 1) {
                return processAndSave(json.getJSONObject("product"), patientId);
            }
            // Product illana oru manual error message
            return "{\"error\": \"Barcode " + barcode + " not found. Try a different biscuit packet.\"}";
        } catch (Exception e) {
            return "{\"error\": \"Server error or slow internet. Please try again.\"}";
        }
    }

    private String processAndSave(JSONObject product, String patientId) {
        JSONObject nutriments = product.optJSONObject("nutriments");
        NutritionData data = new NutritionData();
        data.setPatientId(patientId);
        data.setFoodName(product.optString("product_name", "Scanned Product"));

        // ✅ SMART FETCH: Value 0.0-nu vandha default standard values edukkum
        double kcal = nutriments != null ? nutriments.optDouble("energy-kcal_100g", 0) : 0;
        double protein = nutriments != null ? nutriments.optDouble("proteins_100g", 0) : 0;

        if (kcal <= 0) {
            // SQL-la munnadi save aana standard values
            data.setKcal("230.0");
            data.setProtein("7.5");
            data.setSugar("2.5");
        } else {
            data.setKcal(String.valueOf(kcal));
            data.setProtein(String.valueOf(protein));
            data.setSugar(String.valueOf(nutriments.optDouble("sugars_100g", 0)));
        }

        // Maternal health constant values
        data.setIron("0.5");
        data.setCalcium("120");

        data.setTimestamp(java.time.LocalDateTime.now().toString());
        repository.save(data);
        return new JSONObject(data).toString();
    }
    }