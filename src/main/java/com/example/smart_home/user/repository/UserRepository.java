package com.example.smart_home.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smart_home.user.entity.Users;

public interface UserRepository extends JpaRepository<Users, String> {
    Optional<Users> findByKeycloakSub(String keycloakSub);
}
