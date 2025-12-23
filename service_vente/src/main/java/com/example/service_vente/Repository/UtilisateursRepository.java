package com.example.service_vente.Repository;
import com.example.service_vente.models.Utilisateurs;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UtilisateursRepository extends JpaRepository<Utilisateurs, Integer> {
    Utilisateurs findByEmail(String email);
}
