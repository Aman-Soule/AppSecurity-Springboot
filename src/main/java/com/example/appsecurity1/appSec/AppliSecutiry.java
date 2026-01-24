package com.example.appsecurity1.appSec;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class AppliSecutiry {

//    @GetMapping("/welcome")
//    public String welcome() {
//        return "Hello World! I'm Aman.";
//    }
    @GetMapping("/")
    public String root() {
        return "index";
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
