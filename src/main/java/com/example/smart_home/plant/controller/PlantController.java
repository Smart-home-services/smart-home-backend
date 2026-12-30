package com.example.smart_home.plant.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.smart_home.plant.dto.response.PlantDetailResponse;
import com.example.smart_home.plant.entity.Plants;
import com.example.smart_home.plant.service.PlantService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/plants")
@AllArgsConstructor
public class PlantController {
    private final PlantService plantService;

    @GetMapping()
    public List<Plants> getAllPlant() {
        return plantService.getAllPlants();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlantDetailResponse> getPlantById(@PathVariable String id) {
        return ResponseEntity.ok(plantService.findById(id));
    }

    @GetMapping("/house/{houseId}")
    public ResponseEntity<List<PlantDetailResponse>> getPlantByHouseId(@PathVariable String houseId) {
        return ResponseEntity.ok(plantService.getPlantsOfHouse(houseId));
    }

}
