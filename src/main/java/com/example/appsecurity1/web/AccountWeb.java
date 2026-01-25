package com.example.appsecurity1.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountWeb {

    @GetMapping("/myAcount")
    public String sayHello() {
        return "Voici les informations concernant votre compte";
    }
}
