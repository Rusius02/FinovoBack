package com.example.Finovo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "login"; // retourne login.html depuis resources/templates
    }

    @GetMapping("/")
    public String home() {
        return "home"; // une page home.html simple après login
    }
}
