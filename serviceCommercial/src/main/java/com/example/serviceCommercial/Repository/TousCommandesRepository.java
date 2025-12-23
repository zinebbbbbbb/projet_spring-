package com.example.serviceCommercial.Repository;

import com.example.serviceCommercial.model.TousCommandes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TousCommandesRepository extends JpaRepository<TousCommandes, Long> {
}
