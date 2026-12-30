package com.example.smart_home.plant.service;

import java.util.List;

import com.example.smart_home.plant.dto.response.PlantDetailResponse;
import com.example.smart_home.plant.entity.Plants;

public interface PlantService {
    List<Plants> getAllPlants();

    List<PlantDetailResponse> getPlantsOfHouse(String houseId);

    PlantDetailResponse findById(String id);
}