package com.example.filmgestion.service;

import com.example.filmgestion.model.Film;
import com.example.filmgestion.model.Realisateur;
import com.example.filmgestion.repository.FilmRepository;
import com.example.filmgestion.repository.RealisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FilmService {

    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private RealisateurRepository realisateurRepository;

    public List<Film> getAllFilms() {
        return filmRepository.findAll();
    }

    public Optional<Film> getFilmById(Long id) {
        return filmRepository.findById(id);
    }

    public Film createFilm(Film film) {
        // Ensure Realisateur exists or save it if new (simplified logic)
        if (film.getRealisateur() != null && film.getRealisateur().getId() == null) {
            realisateurRepository.save(film.getRealisateur());
        }
        return filmRepository.save(film);
    }

    public Film updateFilm(Long id, Film filmDetails) {
        return filmRepository.findById(id).map(film -> {
            film.setTitre(filmDetails.getTitre());
            film.setAnnee(filmDetails.getAnnee());
            film.setRealisateur(filmDetails.getRealisateur());
            return filmRepository.save(film);
        }).orElse(null);
    }

    public void deleteFilm(Long id) {
        filmRepository.deleteById(id);
    }
}
