package com.example.service_vente;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HController {
    @GetMapping("/")
    public String home() {
        return "redirect:/vente/login-page"; // redirect to your products page
    }
}