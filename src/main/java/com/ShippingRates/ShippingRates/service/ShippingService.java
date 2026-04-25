package com.ShippingRates.ShippingRates.service;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.ShippingRates.ShippingRates.dto.DdRequest;

@Service
public class ShippingService {

    private final WebClient webClient =
            WebClient.builder()
            .baseUrl("https://api.shippingrates.org")
            .build();

    public Map<String, Object> calculate(DdRequest request) {

        return webClient.post()
                .uri("/api/dd/calculate")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Map.class)
                .block();
    }
}
