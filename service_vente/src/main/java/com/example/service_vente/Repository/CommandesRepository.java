package com.example.service_vente.Repository;

import com.example.service_vente.models.Commandes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandesRepository extends JpaRepository<Commandes, Long> {
}
