package com.example.service_vente.stock;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(
        name ="serviceStock",
        url="${application.config.stock-url}"
)
public interface stock_client {
    @GetMapping("/all")
    List<stockResponse> findAll();


    @PutMapping("/soustraire")
    stockResponse soustraire(
            @RequestParam("qte") Integer qte,
            @RequestParam("codePdt") Long codePdt);



}
