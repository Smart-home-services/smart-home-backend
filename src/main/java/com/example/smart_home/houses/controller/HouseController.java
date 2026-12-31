package com.example.smart_home.houses.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.smart_home.houses.service.HousesService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/houses")
@AllArgsConstructor
public class HouseController {
    private final HousesService housesService;

    public HouseDetailResponse getCurrentUser
}
