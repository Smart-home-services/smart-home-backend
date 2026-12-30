package com.example.smart_home.houses.exception;

import com.example.smart_home.shared.error.ApiException;
import com.example.smart_home.shared.error.ErrorCode;

public class HouseNotFoundException extends ApiException {
    public HouseNotFoundException(String id) {
        super(ErrorCode.NOT_FOUND, "House not found with id: " + id);
    }
}
