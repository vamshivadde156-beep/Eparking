package com.example.eparking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/park")
    public String park() {
        return "park";
    }

    @GetMapping("/exit")
    public String exit() {
        return "exit";
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
}
