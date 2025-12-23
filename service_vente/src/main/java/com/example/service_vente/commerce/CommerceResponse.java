package com.example.service_vente.commerce;

import lombok.Getter;


public record CommerceResponse(
        Long codePdt,
        String nomPdt,
        String descPdt,
        Double prixPdt
) {
}
