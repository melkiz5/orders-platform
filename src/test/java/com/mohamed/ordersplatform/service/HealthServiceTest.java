package com.mohamed.ordersplatform.service;

import com.mohamed.ordersplatform.dto.HealthResponse;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class HealthServiceTest {

    private final HealthService healthService = new HealthService();

    @Test
    void shouldReturnUpStatus() {
        HealthResponse response = healthService.checkHealth();

        assertThat(response.status()).isEqualTo("UP");
        assertThat(response.application()).isEqualTo("orders-platform");
    }
}