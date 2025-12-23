package com.example.serviceCommercial.controller;


import com.example.serviceCommercial.Service.ICommerceService;
import com.example.serviceCommercial.Service.commerceService;
import com.example.serviceCommercial.model.Produits_prix;
import com.example.serviceCommercial.model.TousCommandes;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/commerce")
@AllArgsConstructor
public class commerceController {
    private final commerceService service;
    @GetMapping("/all")
    public List<Produits_prix> returnall(){
        return service.returnall();

    }
    @GetMapping("/find")
    public Produits_prix findById(@RequestParam Long id){
        return  service.findById(id);
    }
    @PostMapping("/create")
    public TousCommandes create(@RequestParam Long codeCmd,@RequestParam String client,@RequestParam Long codePdt,@RequestParam Integer qteCmd,@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateCmd){

        return service.Ajouter(codeCmd,client,codePdt,qteCmd,dateCmd);
    }
}
