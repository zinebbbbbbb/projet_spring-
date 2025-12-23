package com.example.serviceCommercial.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@Table(name = "produits_prix")
@ToString
@NoArgsConstructor
public class Produits_prix {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codePdt;
    private String nomPdt;
    private String descPdt;
    private Double prixPdt;
}
