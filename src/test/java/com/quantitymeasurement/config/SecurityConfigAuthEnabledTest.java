package com.quantitymeasurement.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@TestPropertySource(properties = "app.security.require-auth=true")
class SecurityConfigAuthEnabledTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldRequireAuthenticationForApiWhenEnabled() throws Exception {
        mockMvc.perform(get("/api/v1/quantities/history"))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(get("/api/v1/quantities/history")
                        .with(httpBasic("user", "password")))
                .andExpect(status().isOk());
    }

    @Test
    void shouldKeepActuatorHealthPublicWhenApiAuthEnabled() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk());
    }
}
