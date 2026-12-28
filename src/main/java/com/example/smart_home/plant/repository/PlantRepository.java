package com.example.smart_home.plant.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smart_home.plant.entity.Plants;


public interface PlantRepository extends JpaRepository<Plants, String> {
}