package com.example.smart_home.houses.service;

import com.example.smart_home.houses.entity.Houses;

public interface HousesService {
    Houses getHouseAccess(String userId, String houseId);
}
