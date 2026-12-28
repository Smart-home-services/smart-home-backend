package com.example.smart_home.shared.security;

import java.util.Set;

public record CurrentActor(
        String userId,
        String keycloakSub,
        String email,
        String name,
        Set<String> roles) {
}
