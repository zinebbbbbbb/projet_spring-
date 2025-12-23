package com.example.service_vente.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Produits {
        private Long codePdt;
        private String nomPdt;
        private Integer qtePdt;
        private Double prix;
}
