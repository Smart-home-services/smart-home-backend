package com.example.smart_home;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.example.smart_home.shared.security.CurrentActor;
import com.example.smart_home.shared.security.CurrentActorProvider;
import com.example.smart_home.user.entity.Users;
import com.example.smart_home.user.repository.UserRepository;

@SpringBootTest
@ActiveProfiles("test")
class SecurityIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    private MockMvc mockMvc;

    @Autowired
    private CurrentActorProvider currentActorProvider;

    @Autowired
    private UserRepository userRepository;

    @MockitoBean
    private JwtDecoder jwtDecoder;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext)
                .apply(springSecurity())
                .build();
        SecurityContextHolder.clearContext();
        userRepository.deleteAll();
    }

    @Test
    void unauthenticatedApiRequestReturnsStructured401Json() throws Exception {
        mockMvc.perform(get("/api/v1/plants"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.status").value(401))
                .andExpect(jsonPath("$.code").value("UNAUTHORIZED"))
                .andExpect(jsonPath("$.path").value("/api/v1/plants"));
    }

    @Test
    void authenticatedApiRequestWithJwtSucceeds() throws Exception {
        mockMvc.perform(get("/api/v1/plants")
                        .with(jwt().jwt(builder -> builder
                                .subject("kc-sub-123")
                                .claim("email", "alice@example.com")
                                .claim("name", "Alice"))))
                .andExpect(status().isOk());
    }

    @Test
    void currentActorProviderJitProvisionsAndReusesLocalUser() {
        Jwt jwt = Jwt.withTokenValue("mock-token")
                .header("alg", "none")
                .subject("kc-sub-jit-1")
                .claim("email", "bob@example.com")
                .claim("name", "Bob")
                .claim("realm_access", Map.of("roles", List.of("user")))
                .build();

        SecurityContextHolder.getContext().setAuthentication(new JwtAuthenticationToken(jwt, List.of()));

        CurrentActor first = currentActorProvider.requireCurrentActor();
        CurrentActor second = currentActorProvider.requireCurrentActor();

        assertThat(first.userId()).isNotBlank();
        assertThat(second.userId()).isEqualTo(first.userId());
        assertThat(first.keycloakSub()).isEqualTo("kc-sub-jit-1");
        assertThat(first.email()).isEqualTo("bob@example.com");
        assertThat(userRepository.count()).isEqualTo(1);
    }

    @Test
    void disabledUserIsRejected() {
        Users disabled = Users.fromKeycloak("kc-disabled", "disabled@example.com", "Disabled");
        disabled.setActive(false);
        userRepository.saveAndFlush(disabled);

        Jwt jwt = Jwt.withTokenValue("mock-token")
                .header("alg", "none")
                .subject("kc-disabled")
                .build();
        SecurityContextHolder.getContext().setAuthentication(new JwtAuthenticationToken(jwt, List.of()));

        assertThatThrownBy(() -> currentActorProvider.requireCurrentActor())
                .isInstanceOf(AccessDeniedException.class)
                .hasMessageContaining("disabled");
    }
}
