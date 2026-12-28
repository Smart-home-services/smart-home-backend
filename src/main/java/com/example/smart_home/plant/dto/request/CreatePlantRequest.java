package com.example.smart_home.plant.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreatePlantRequest(
        @NotBlank @Size(max = 120) String name,
        @NotNull String houseId) {
}
