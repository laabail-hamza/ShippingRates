package com.ShippingRates.ShippingRates.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ShippingRates.ShippingRates.dto.DdRequest;
import com.ShippingRates.ShippingRates.service.ShippingService;

@RestController
@RequestMapping("/api/shipping")
public class ShippingController {

    private final ShippingService service;

    public ShippingController(ShippingService service) {
        this.service = service;
    }

    @PostMapping("/dd")
    public Object calculate(@RequestBody DdRequest request) {
        return service.calculate(request);
    }
}