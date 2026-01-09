package com.example.ci.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class publicController {

    @GetMapping("/hello")
    public String getHello() {
        return "Hello!";
    }

    @GetMapping
    public String getGreeting() {
        return "Welcome!";
    }
}
