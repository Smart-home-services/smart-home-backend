package com.example.smart_home.plant.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.smart_home.plant.dto.response.PlantDetailResponse;
import com.example.smart_home.plant.entity.Plants;
import com.example.smart_home.plant.exception.PlantNotFoundException;
import com.example.smart_home.plant.mapper.PlantMapper;
import com.example.smart_home.plant.repository.PlantRepository;
import com.example.smart_home.plant.service.PlantService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor()
public class PlantServiceImpl implements PlantService {
    private final PlantRepository plantRepository;
    private final PlantMapper plantMapper;

    @Override
    public List<Plants> getAllPlants() {
        return plantRepository.findAll();
    }

    @Override
    public PlantDetailResponse findById(String id) {
        return plantRepository.findById(id)
            .map(plantMapper::toResponse)
        .orElseThrow(() -> new PlantNotFoundException(id));
    }

}
