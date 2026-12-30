package com.example.smart_home.houses.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smart_home.houses.entity.Houses;

public interface HousesRepository extends JpaRepository<Houses, String> {
}
