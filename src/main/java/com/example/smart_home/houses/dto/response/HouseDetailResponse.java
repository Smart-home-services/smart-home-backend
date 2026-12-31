package com.example.smart_home.houses.dto.response;

import java.util.List;

public record HouseDetailResponse (
    String id,
    String address,
    OwnerSummary owner,
    List<PlantSumary> plants
) {
    public record OwnerSummary(
        String id,
        String email,
        String name,
        String phoneNumber,
        String avatar,
        boolean active
    ){}

    public record PlantSumary (
        String id,
        String name,
        List<String> images,
        String position
    ) {    
    }
}

