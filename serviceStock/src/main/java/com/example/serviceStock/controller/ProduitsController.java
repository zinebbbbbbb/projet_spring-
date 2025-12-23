package com.example.serviceStock.controller;

import com.example.serviceStock.Dto.ProductDto;
import com.example.serviceStock.model.ProduitsStock;
import com.example.serviceStock.service.ProduitServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produits")
@AllArgsConstructor
public class ProduitsController  {
    private final ProduitServiceImpl produitService;
    @PutMapping("/soustraire")
    public ResponseEntity<ProductDto> soustraire(@RequestParam Integer qte,
                                                 @RequestParam  Long codePdt) throws  Exception{
        try{
        ProductDto productDto = new ProductDto();

        ProduitsStock pp =  produitService.soustraireQuantite(qte,codePdt);
        productDto.setCodePdt(codePdt);
        productDto.setQtePdt(pp.getQtePdt());
        return ResponseEntity.ok(productDto);
    } catch (RuntimeException e) {
        return ResponseEntity.badRequest().build();
    }
    }
    @GetMapping("/all")
    public List<ProduitsStock> findAll(){
        List<ProduitsStock>all = produitService.allProduitStocks().stream().toList();
        return all;
    }
    @PostMapping("/create")
    public ProductDto createProduit(@RequestBody ProductDto pp){
        produitService.createProduct(pp);
        return pp;
    }
    @DeleteMapping("/delete")
    public void deleteProduit(@RequestParam Integer id){
        produitService.deleteProduct(id);
    }
    @PutMapping("/update/{id}")
    public ProduitsStock updateProduit(@PathVariable Integer id, @RequestBody ProductDto pp){
        return produitService.updateProduct(pp,id);
    }
    @GetMapping("/find")
    public ProduitsStock findByCode(@RequestParam Long codePdt){
        return produitService.findByCode(codePdt);
    }
}
