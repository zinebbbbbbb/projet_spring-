package com.example.serviceCommercial.Dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class CreateCommandeRequest {
    private Long codeCmd;
    private String client;
    private Long codePdt;
    private Integer qteCmd;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateCmd;
}
