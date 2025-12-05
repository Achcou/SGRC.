package com.reclamations.sgrc.controller;

import com.reclamations.sgrc.model.Reclamation;
import com.reclamations.sgrc.repository.ReclamationRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reclamations")
@CrossOrigin(origins = "*") // pour éviter les erreurs CORS si tu ajoutes un front
public class ReclamationController {

    private final ReclamationRepository repository;

    public ReclamationController(ReclamationRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Reclamation> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Reclamation create(@RequestBody Reclamation reclamation) {
        reclamation.setDateSoumission(java.time.LocalDateTime.now());
        reclamation.setStatut("En attente");
        return repository.save(reclamation);
    }

    @GetMapping("/{id}")
    public Reclamation getById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public Reclamation update(@PathVariable Long id, @RequestBody Reclamation r) {
        Reclamation reclamation = repository.findById(id).orElseThrow();
        reclamation.setTitre(r.getTitre());
        reclamation.setDescription(r.getDescription());
        reclamation.setStatut(r.getStatut());
        return repository.save(reclamation);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
