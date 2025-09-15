package com.example.learnspringframework.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @GetMapping("/details")
    public String details() {

        // Nombre de la plantilla thymeleaf en la carpeta templates
        return "details";
    }
}
