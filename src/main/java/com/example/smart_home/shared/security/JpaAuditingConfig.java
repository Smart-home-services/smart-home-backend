package com.example.smart_home.shared.security;

import java.util.Optional;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class JpaAuditingConfig {

    @Bean
    public AuditorAware<String> auditorProvider(CurrentActorProvider currentActorProvider) {
        return () -> {
            try {
                return currentActorProvider.getCurrentActor().map(CurrentActor::userId);
            } catch (Exception ex) {
                return Optional.empty();
            }
        };
    }
}
