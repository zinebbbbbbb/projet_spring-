package com.example.serviceCommercial.Service;

import com.example.serviceCommercial.model.Produits_prix;
import com.example.serviceCommercial.model.TousCommandes;

import java.time.LocalDate;
import java.util.List;

public interface ICommerceService {

    List<Produits_prix> returnall();
    TousCommandes Ajouter(Long codeCmd, String client, Long codePdt, Integer qteCmd, LocalDate dateCmd);
}
