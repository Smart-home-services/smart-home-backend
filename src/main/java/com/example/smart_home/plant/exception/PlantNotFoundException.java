package com.example.smart_home.plant.exception;

import com.example.smart_home.shared.error.ApiException;
import com.example.smart_home.shared.error.ErrorCode;

public class PlantNotFoundException extends ApiException {

    public PlantNotFoundException(String id) {
        super(ErrorCode.NOT_FOUND, "Plant not found with id: " + id);
    }
}