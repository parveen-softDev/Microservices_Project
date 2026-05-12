package com.telemune.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final RestTemplate restTemplate;

    public OrderController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/{userId}")
    public String getOrder(@PathVariable Long userId) {

        String user = restTemplate.getForObject(
            "http://user-service/users/" + userId,
            String.class
        );

        return "Order details for user: " + user;
    }
}