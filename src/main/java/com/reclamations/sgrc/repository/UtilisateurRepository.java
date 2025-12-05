package com.reclamations.sgrc.repository;

import com.reclamations.sgrc.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
}
