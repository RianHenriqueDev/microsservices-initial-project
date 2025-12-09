package com.rianhenrique.rocketseat.service.tasks.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {


    // Recuperando a propriedade do service-one.properties
    @Value("${message: Hello default}")
    private String message;


    @GetMapping("/message")
    public String getMessage() {
        return this.message;
    }

    
}
