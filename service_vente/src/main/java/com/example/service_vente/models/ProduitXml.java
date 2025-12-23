package com.example.service_vente.models;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@NoArgsConstructor
@AllArgsConstructor
public class ProduitXml {

    private Long code;
    private String nom;
    private Double prix;
    private Integer quantite;
    @XmlElement
    public Long getCode() {
        return code;
    }
    @XmlElement
    public Double getPrix() {
        return prix;
    }
    @XmlElement
    public String getNom() {
        return nom;
    }
    @XmlElement
    public Integer getQuantite() {
        return quantite;
    }

}


