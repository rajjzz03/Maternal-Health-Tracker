package com.example.demo.model;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "nutrition_history")
@Data
public class NutritionData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String patientId;
    private String foodName;
    private String kcal;
    private String protein;
    private String iron;
    private String calcium;
    private String sugar;
    private String timestamp;
}