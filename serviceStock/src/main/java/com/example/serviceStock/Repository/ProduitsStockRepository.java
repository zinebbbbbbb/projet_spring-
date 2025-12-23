package com.example.serviceStock.Repository;

import com.example.serviceStock.model.ProduitsStock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProduitsStockRepository extends JpaRepository<ProduitsStock,Integer> {
    List<ProduitsStock> findAll();
    ProduitsStock findByCodePdt(Long codePdt);
    Optional<ProduitsStock> findByCodeStock(int codeStock);

}


