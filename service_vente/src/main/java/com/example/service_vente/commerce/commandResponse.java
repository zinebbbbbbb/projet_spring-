package com.example.service_vente.commerce;

import java.time.LocalDate;

public record commandResponse(

        Long codeTousCmd,
        Long codeCmd,
        String client,
        Long codePdt,
        Integer qteCmd,
        LocalDate dateCmd

) {
}
