package com.example.demo.repository;
import com.example.demo.model.NutritionData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NutritionRepository extends JpaRepository<NutritionData, Long> {
}