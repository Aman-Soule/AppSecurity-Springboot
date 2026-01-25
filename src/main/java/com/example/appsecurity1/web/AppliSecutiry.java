package com.example.appsecurity1.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppliSecutiry {

    @GetMapping("/welcome")
    public String welcome() {
        return "Hello World! I'm Aman.";
    }
    @GetMapping("/login-success")
    public String loginSuccess() {
        return "Connexion réussie ! Bienvenue Aman.";
    }
}
