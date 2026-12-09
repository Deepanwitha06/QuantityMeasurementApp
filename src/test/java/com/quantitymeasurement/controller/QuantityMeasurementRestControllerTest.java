package com.quantitymeasurement.controller;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.quantitymeasurement.repository.QuantityMeasurementJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class QuantityMeasurementRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private QuantityMeasurementJpaRepository jpaRepository;

    @BeforeEach
    void setUp() {
        jpaRepository.deleteAll();
    }

    @Test
    void shouldCompareQuantitiesAndPersistMeasurement() throws Exception {
        String payload = """
                {
                  "firstQuantity": { "value": 1.0, "unit": "FEET" },
                  "secondQuantity": { "value": 12.0, "unit": "INCHES" }
                }
                """;

        mockMvc.perform(post("/api/v1/quantities/compare")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation").value("COMPARE"))
                .andExpect(jsonPath("$.equal").value(true))
                .andExpect(jsonPath("$.resultValue").value(1.0))
                .andExpect(jsonPath("$.resultUnit").value("boolean"));

        assertEquals(1L, jpaRepository.count());
    }

    @Test
    void shouldConvertTemperatureQuantities() throws Exception {
        String payload = """
                {
                  "quantity": { "value": 100.0, "unit": "CELSIUS", "category": "TemperatureUnit" },
                  "targetUnit": "FAHRENHEIT"
                }
                """;

        mockMvc.perform(post("/api/v1/quantities/convert")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation").value("CONVERT"))
                .andExpect(jsonPath("$.resultValue").value(closeTo(212.0, 0.001)))
                .andExpect(jsonPath("$.resultUnit").value("FAHRENHEIT"));
    }

    @Test
    void shouldAddQuantitiesWithTargetUnit() throws Exception {
        String payload = """
                {
                  "firstQuantity": { "value": 1.0, "unit": "FEET" },
                  "secondQuantity": { "value": 12.0, "unit": "INCHES" },
                  "targetUnit": "INCHES"
                }
                """;

        mockMvc.perform(post("/api/v1/quantities/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation").value("ADD"))
                .andExpect(jsonPath("$.resultValue").value(closeTo(24.0, 0.001)))
                .andExpect(jsonPath("$.resultUnit").value("INCHES"));
    }

    @Test
    void shouldSubtractAndDivideVolumes() throws Exception {
        String subtractPayload = """
                {
                  "firstQuantity": { "value": 5.0, "unit": "LITRE" },
                  "secondQuantity": { "value": 500.0, "unit": "MILLILITRE" }
                }
                """;

        mockMvc.perform(post("/api/v1/quantities/subtract")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(subtractPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation").value("SUBTRACT"))
                .andExpect(jsonPath("$.resultValue").value(closeTo(4.5, 0.001)))
                .andExpect(jsonPath("$.resultUnit").value("LITRE"));

        String dividePayload = """
                {
                  "firstQuantity": { "value": 2.0, "unit": "KILOGRAM" },
                  "secondQuantity": { "value": 500.0, "unit": "GRAM" }
                }
                """;

        mockMvc.perform(post("/api/v1/quantities/divide")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(dividePayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation").value("DIVIDE"))
                .andExpect(jsonPath("$.resultValue").value(closeTo(4.0, 0.001)))
                .andExpect(jsonPath("$.resultUnit").value("ratio"));
    }

    @Test
    void shouldSupportXmlContentNegotiation() throws Exception {
        String xmlPayload = """
                <BinaryQuantityRequestDTO>
                    <firstQuantity>
                        <value>1.0</value>
                        <unit>FEET</unit>
                    </firstQuantity>
                    <secondQuantity>
                        <value>2.0</value>
                        <unit>FEET</unit>
                    </secondQuantity>
                </BinaryQuantityRequestDTO>
                """;

        mockMvc.perform(post("/api/v1/quantities/add")
                        .contentType(MediaType.APPLICATION_XML)
                        .accept(MediaType.APPLICATION_XML)
                        .content(xmlPayload))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_XML))
                .andExpect(xpath("/measurementResponse/operation").string("ADD"))
                .andExpect(xpath("/measurementResponse/resultValue").string("3.0"))
                .andExpect(xpath("/measurementResponse/resultUnit").string("FEET"));
    }

    @Test
    void shouldQueryAndDeleteHistoryEndpoints() throws Exception {
        QuantityMeasurementEntity saved = jpaRepository.save(
                new QuantityMeasurementEntity(
                        "ADD", 1.0, "FEET", 1.0, "FEET", 2.0, "FEET"));
        jpaRepository.save(new QuantityMeasurementEntity(
                "DIVIDE", 6.0, "FEET", 2.0, "FEET", 3.0, "ratio"));

        mockMvc.perform(get("/api/v1/quantities/history"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)));

        mockMvc.perform(get("/api/v1/quantities/history/operation/ADD"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(saved.getId()));

        mockMvc.perform(get("/api/v1/quantities/history/{id}", saved.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operation").value("ADD"));

        mockMvc.perform(get("/api/v1/quantities/count").param("operation", "ADD"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(1));

        mockMvc.perform(delete("/api/v1/quantities/history/{id}", saved.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/v1/quantities/history/{id}", saved.getId()))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));

        mockMvc.perform(delete("/api/v1/quantities/history"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/v1/quantities/count"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(0));
    }

    @Test
    void shouldReturnAppropriateHttpStatusCodesForInvalidRequests() throws Exception {
        String invalidPayload = """
                {
                  "firstQuantity": { "unit": "" },
                  "secondQuantity": { "value": 1.0, "unit": "FEET" }
                }
                """;

        mockMvc.perform(post("/api/v1/quantities/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidPayload))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.validationErrors").exists());

        String mismatchedCategories = """
                {
                  "firstQuantity": { "value": 1.0, "unit": "FEET" },
                  "secondQuantity": { "value": 1.0, "unit": "KILOGRAM" }
                }
                """;

        mockMvc.perform(post("/api/v1/quantities/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mismatchedCategories))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));

        String divideByZero = """
                {
                  "firstQuantity": { "value": 5.0, "unit": "FEET" },
                  "secondQuantity": { "value": 0.0, "unit": "FEET" }
                }
                """;

        mockMvc.perform(post("/api/v1/quantities/divide")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(divideByZero))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value(containsString("zero")));

        String temperatureAdd = """
                {
                  "firstQuantity": { "value": 20.0, "unit": "CELSIUS" },
                  "secondQuantity": { "value": 10.0, "unit": "CELSIUS" }
                }
                """;

        mockMvc.perform(post("/api/v1/quantities/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(temperatureAdd))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.status").value(422));
    }

    @Test
    void shouldExposeActuatorHealthAndOpenApiDocs() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));

        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.paths['/api/v1/quantities/add']").exists());
    }

    @Test
    void shouldProtectSensitiveActuatorEndpointsWhenUnauthenticated() throws Exception {
        mockMvc.perform(get("/actuator/metrics"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void shouldAllowAdminAccessToActuatorMetrics() throws Exception {
        mockMvc.perform(get("/actuator/metrics"))
                .andExpect(status().isOk());
    }
}
