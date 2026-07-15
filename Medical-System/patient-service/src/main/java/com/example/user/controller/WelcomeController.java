package com.example.user.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/welcome")
@RefreshScope
public class WelcomeController {
    @Value("${app.welcome}")
    private String welcome;

    @GetMapping
    public String welcome() {
        return welcome;
    }
}
