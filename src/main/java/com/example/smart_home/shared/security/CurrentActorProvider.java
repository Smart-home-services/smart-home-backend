package com.example.smart_home.shared.security;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.example.smart_home.user.entity.Users;
import com.example.smart_home.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CurrentActorProvider {

    private final UserRepository userRepository;

    @Transactional
    public Optional<CurrentActor> getCurrentActor() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!(authentication instanceof JwtAuthenticationToken jwtAuth) || !jwtAuth.isAuthenticated()) {
            return Optional.empty();
        }

        Jwt jwt = jwtAuth.getToken();
        String sub = jwt.getSubject();
        if (sub == null || sub.isBlank()) {
            return Optional.empty();
        }

        String email = jwt.getClaimAsString("email");
        String displayName = firstNonBlank(
                jwt.getClaimAsString("name"),
                jwt.getClaimAsString("preferred_username"),
                email,
                sub);

        Users user = resolveOrProvisionUser(sub, email, displayName);
        if (!user.isActive()) {
            throw new AccessDeniedException("User account is disabled");
        }

        Set<String> roles = jwtAuth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toUnmodifiableSet());

        return Optional.of(new CurrentActor(
                user.getId(),
                sub,
                user.getEmail(),
                user.getName(),
                roles));
    }

    @Transactional
    public CurrentActor requireCurrentActor() {
        return getCurrentActor()
                .orElseThrow(() -> new AccessDeniedException("Authenticated user is required"));
    }

    private Users resolveOrProvisionUser(String sub, String email, String displayName) {
        return userRepository.findByKeycloakSub(sub)
                .orElseGet(() -> provisionUser(sub, email, displayName));
    }

    private Users provisionUser(String sub, String email, String displayName) {
        try {
            return userRepository.saveAndFlush(Users.fromKeycloak(sub, email, displayName));
        } catch (DataIntegrityViolationException ex) {
            return userRepository.findByKeycloakSub(sub)
                    .orElseThrow(() -> ex);
        }
    }

    private static String firstNonBlank(String... candidates) {
        for (String candidate : candidates) {
            if (candidate != null && !candidate.isBlank()) {
                return candidate;
            }
        }
        return null;
    }
}
