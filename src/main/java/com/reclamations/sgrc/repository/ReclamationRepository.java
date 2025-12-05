package com.reclamations.sgrc.repository;

import com.reclamations.sgrc.model.Reclamation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReclamationRepository extends JpaRepository<Reclamation, Long> {
}
