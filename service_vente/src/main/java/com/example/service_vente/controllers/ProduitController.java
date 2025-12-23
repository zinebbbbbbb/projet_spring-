package com.example.service_vente.controllers;

import com.example.service_vente.Dto.Produits;
import com.example.service_vente.commerce.CommerceResponse;
import com.example.service_vente.models.Commandes;
import com.example.service_vente.models.Utilisateurs;
import com.example.service_vente.service.venteService;
import lombok.RequiredArgsConstructor;
import org.apache.fop.apps.FOPException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/vente")
public class ProduitController {
    private final venteService venteService;

    @GetMapping("/produits")
    public String produits(Model model) {
        List<Produits> pr = venteService.returnall();
        model.addAttribute("produits", pr);
        return "produits";
    }

    @GetMapping("/login-page")  // Change to different path
    public String loginPage() {
        return "login";

    }

    @GetMapping("/register-page")  // Change to different path
    public String registerPage() {
        return "register";
    }

}
