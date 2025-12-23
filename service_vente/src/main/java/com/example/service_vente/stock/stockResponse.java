package com.example.service_vente.stock;

import lombok.Getter;


public record stockResponse(
        Long codePdt,
        Integer qtePdt
) {
}
