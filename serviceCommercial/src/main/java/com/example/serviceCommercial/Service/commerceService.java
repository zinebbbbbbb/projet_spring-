package com.example.serviceCommercial.Service;

import com.example.serviceCommercial.Repository.Produits_prixRepository;
import com.example.serviceCommercial.Repository.TousCommandesRepository;
import com.example.serviceCommercial.model.Produits_prix;
import com.example.serviceCommercial.model.TousCommandes;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
public class commerceService implements ICommerceService {
    private final Produits_prixRepository produitsRepository;
    private final TousCommandesRepository commandesRepository;
    @Override
    public List<Produits_prix> returnall() {
        return produitsRepository.findAll();
    }

    @Override
    public TousCommandes Ajouter(Long codeCmd, String client, Long codePdt, Integer qteCmd, LocalDate dateCmd) {
        TousCommandes tousCommandes = new TousCommandes();
        tousCommandes.setCodeCmd(codeCmd);
        tousCommandes.setClient(client);
        tousCommandes.setCodePdt(codePdt);
        tousCommandes.setQteCmd(qteCmd);
        tousCommandes.setDateCmd(dateCmd);

        return commandesRepository.save(tousCommandes);
    }
    public Produits_prix findById(Long idProd) {
        return produitsRepository.findByCodePdt(idProd);
    }
}
