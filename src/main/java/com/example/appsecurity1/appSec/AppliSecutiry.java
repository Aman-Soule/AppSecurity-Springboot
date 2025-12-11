package com.example.appsecurity1.appSec;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppliSecutiry {

//    @GetMapping("/welcome")
//    public String welcome() {
//        return "Hello World! I'm Aman.";
//    }
    @GetMapping("/")
    public String root() {
        return "Bienvenu";
    }

    @GetMapping("/home")
    public String home() {
        return "index.html";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
