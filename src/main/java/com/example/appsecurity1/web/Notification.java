package com.example.appsecurity1.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Notification {

    @GetMapping("/notifications")
    public String notification() {
            return "notification";
    }

}
