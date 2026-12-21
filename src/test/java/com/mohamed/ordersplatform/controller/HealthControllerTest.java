package com.mohamed.ordersplatform.controller;

import com.mohamed.ordersplatform.dto.HealthResponse;
import com.mohamed.ordersplatform.service.HealthService;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class HealthControllerTest {

    @Test
    void shouldReturnHealthResponse() {
        HealthService healthService = mock(HealthService.class);
        when(healthService.checkHealth())
                .thenReturn(new HealthResponse("UP", "orders-platform"));

        HealthController controller = new HealthController(healthService);

        ResponseEntity<HealthResponse> response = controller.health();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().status()).isEqualTo("UP");
        assertThat(response.getBody().application()).isEqualTo("orders-platform");
    }
}