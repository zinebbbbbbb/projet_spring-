package com.example.serviceCommercial.Repository;

import com.example.serviceCommercial.model.Produits_prix;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Produits_prixRepository extends JpaRepository<Produits_prix, Long> {
    Produits_prix findByCodePdt(Long codePdt);
}
