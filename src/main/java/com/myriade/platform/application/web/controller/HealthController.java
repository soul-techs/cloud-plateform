package com.myriade.platform.application.web.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.myriade.platform.configuration.*;

@RestController
public class HealthController {
    @GetMapping("/health")
    public String health() {
        return "{\"status\":\"OK\"}";
    }

    @GetMapping("/")
    public String root() {
        return "{\"message\":\"Myriade API\"}";
    }

}
