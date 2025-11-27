package com.example.filmgestion.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Film {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    @NotNull(message = "L'année est obligatoire")
    @Min(value = 1888, message = "L'année doit être valide")
    private Integer annee;

    @ManyToOne
    @JoinColumn(name = "realisateur_id")
    private Realisateur realisateur;
}
