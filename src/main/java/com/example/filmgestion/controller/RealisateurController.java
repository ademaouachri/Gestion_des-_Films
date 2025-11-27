package com.example.filmgestion.controller;

import com.example.filmgestion.model.Realisateur;
import com.example.filmgestion.repository.RealisateurRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/realisateurs")
public class RealisateurController {

    @Autowired
    private RealisateurRepository realisateurRepository;

    @GetMapping
    public List<Realisateur> getAllRealisateurs() {
        return realisateurRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Realisateur> getRealisateurById(@PathVariable Long id) {
        return realisateurRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Realisateur createRealisateur(@Valid @RequestBody Realisateur realisateur) {
        return realisateurRepository.save(realisateur);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Realisateur> updateRealisateur(@PathVariable Long id,
            @Valid @RequestBody Realisateur realisateurDetails) {
        return realisateurRepository.findById(id).map(realisateur -> {
            realisateur.setNom(realisateurDetails.getNom());
            realisateur.setPrenom(realisateurDetails.getPrenom());
            return ResponseEntity.ok(realisateurRepository.save(realisateur));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteRealisateur(@PathVariable Long id) {
        realisateurRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
