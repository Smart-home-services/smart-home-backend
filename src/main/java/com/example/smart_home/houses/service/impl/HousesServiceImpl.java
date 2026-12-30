package com.example.smart_home.houses.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.smart_home.houses.entity.Houses;
import com.example.smart_home.houses.exception.HouseNotFoundException;
import com.example.smart_home.houses.exception.NoAccessException;
import com.example.smart_home.houses.repository.HousesRepository;
import com.example.smart_home.houses.service.HousesService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class HousesServiceImpl implements HousesService {

    private final HousesRepository housesRepository;

    @Override
    @Transactional(readOnly = true)
    public Houses getHouseAccess(String userId, String houseId) {
        Houses targetHouse = housesRepository.findById(houseId)
                .orElseThrow(() -> new HouseNotFoundException(houseId));
        boolean isOwner = targetHouse.getCreatedBy().getId().equals(userId);
        if (isOwner) {
            return targetHouse;
        }
        targetHouse.getMembers().stream().filter(m -> m.getId().equals(userId)).findFirst()
                .orElseThrow(() -> new NoAccessException(userId, houseId));
        return targetHouse;
    }

}
