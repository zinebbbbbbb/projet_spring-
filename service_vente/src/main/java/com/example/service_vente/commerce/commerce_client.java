package com.example.service_vente.commerce;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@FeignClient(
        name ="serviceCommercial",
        url="${application.config.commerce-url}"
)
public interface commerce_client{
    @GetMapping("/all")
    List<CommerceResponse> returnall();
    @PostMapping("/create")
    commandResponse create(
            @RequestParam("codeCmd") Long codeCmd,
            @RequestParam("client") String client,
            @RequestParam("codePdt") Long codePdt,
            @RequestParam("qteCmd") Integer qteCmd,
            @RequestParam("dateCmd") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateCmd
    );
    @GetMapping("/find")
    CommerceResponse findById(@RequestParam("id") Long id);
}
