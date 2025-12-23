package com.example.serviceStock.service;

import com.example.serviceStock.Dto.ProductDto;
import com.example.serviceStock.Repository.ProduitsStockRepository;
import com.example.serviceStock.model.ProduitsStock;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ProduitServiceImpl implements IProduitService {
    private final ProduitsStockRepository produitsRepository;


    @Override
    public List<ProduitsStock> allProduitStocks() {
        return produitsRepository.findAll();
    }

    public ProduitsStock findByCode(Long codePdt) {
        return produitsRepository.findByCodePdt(codePdt);
    }

    @Override
    public ProduitsStock soustraireQuantite(int qte, Long codepdt) {
        ProduitsStock pp =  produitsRepository.findByCodePdt(codepdt);
        if(pp == null || pp.getQtePdt()<qte){throw new RuntimeException();}
        pp.setQtePdt(pp.getQtePdt() - qte);
        produitsRepository.save(pp);
        return pp;
    }

    @Override
    public ProduitsStock createProduct(ProductDto pp) {
        ProduitsStock ps = new ProduitsStock();
        ps.setCodePdt(pp.getCodePdt());
        ps.setQtePdt(pp.getQtePdt());
        return produitsRepository.save(ps);

    }

    @Override
    public ProduitsStock updateProduct(ProductDto pp, Integer id) {
        ProduitsStock pp1 = produitsRepository.findByCodeStock(id).orElseThrow();
        pp1.setQtePdt(pp.getQtePdt());
        pp1.setCodePdt(pp.getCodePdt());
        return produitsRepository.save(pp1);

    }

    @Override
    public void deleteProduct(Integer id) {
        produitsRepository.deleteById(id);
    }

}
