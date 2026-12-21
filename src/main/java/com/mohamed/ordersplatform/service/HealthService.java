package com.mohamed.ordersplatform.service;

import com.mohamed.ordersplatform.dto.HealthResponse;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

    public HealthResponse checkHealth(){
        return new HealthResponse("UP", "orders-platform");
    }
}
