package com.example.smart_home.plant.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.smart_home.houses.entity.Houses;
import com.example.smart_home.plant.dto.response.PlantDetailResponse;
import com.example.smart_home.plant.entity.Plants;
import com.example.smart_home.wateringLogs.entity.WateringLogs;

@Mapper(componentModel = "spring")
public interface PlantMapper {

    @Mapping(target = "house", source = "house")
    @Mapping(target = "wateringLogs", source = "wateringLogs")
    PlantDetailResponse toResponse(Plants plant);

    PlantDetailResponse.WateringLogSummary toWateringLogSummary(WateringLogs log);

    PlantDetailResponse.HouseSummary toHouseSummary(Houses house);
}
