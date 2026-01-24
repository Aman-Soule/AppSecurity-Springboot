package com.example.appsecurity1.appSec;

import com.example.appsecurity1.AppSecurity1Application;
import org.springframework.boot.SpringApplication;
import org.springframework.web.bind.annotation.GetMapping;

public class Notification {

    @GetMapping("/notifications")
    public String notification() {
            return "notification";
    }

}
