package com.example.demo.controller;

import com.example.demo.service.CalculatorService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/calculator")
@CrossOrigin(origins = "*")
public class CalculatorController {

    private final CalculatorService service;

    public CalculatorController(CalculatorService service) {
        this.service = service;
    }

    @GetMapping("/calculate")
    public double calculate(
            @RequestParam double a,
            @RequestParam double b,
            @RequestParam String operation) {
        return service.calculate(a, b, operation);
    }
}
