package com.example.serviceStock.service;



import com.example.serviceStock.Dto.ProductDto;
import com.example.serviceStock.model.ProduitsStock;


import java.util.List;

public interface IProduitService {

    List<ProduitsStock> allProduitStocks();
    ProduitsStock soustraireQuantite(int qte, Long codepdt);
    ProduitsStock createProduct(ProductDto pp);
    ProduitsStock updateProduct(ProductDto pp, Integer id);
    void deleteProduct(Integer id);
}
