package com.example.smart_home.houses.mapper;

import java.util.List;

import org.mapstruct.Context;
import org.mapstruct.Mapper;

import com.example.smart_home.houses.dto.response.HouseDetailResponse;
import com.example.smart_home.houses.entity.Houses;
import com.example.smart_home.plant.entity.Plants;
import com.example.smart_home.user.entity.Users;

@Mapper(componentModel = "spring")
public interface HouseMapper {
    HouseDetailResponse toResponse(@Context Houses house);

    default HouseDetailResponse.OwnerSummary toOwnerSummary(@Context Houses house) {
        Users owner = house.getCreatedBy();
        return new HouseDetailResponse.OwnerSummary(
                owner.getId(),
                owner.getEmail(),
                owner.getName(),
                owner.getPhoneNumber(),
                owner.getAvatar(),
                owner.isActive());
    }

    default List<HouseDetailResponse.PlantSumary> toPlantSummary(@Context Houses house) {
        List<Plants> plants = house.getPlants();
        return plants.stream()
                .map(plant -> new HouseDetailResponse.PlantSumary(
                        plant.getId(),
                        plant.getName(),
                        plant.getImages(),
                        plant.getPosition()))
                .toList();
    }
}
