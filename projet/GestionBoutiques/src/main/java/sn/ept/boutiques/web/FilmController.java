package sn.ept.boutiques.web;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import sn.ept.boutiques.catalogue.Acteur;
import sn.ept.boutiques.catalogue.Categorie;
import sn.ept.boutiques.catalogue.Film;
import sn.ept.boutiques.catalogue.FilmRepository;

import java.util.List;

@RestController
@RequestMapping("/api/films")
public class FilmController {

    private final FilmRepository films;

    public FilmController(FilmRepository films) {
        this.films = films;
    }

    @GetMapping
    @Transactional(readOnly = true)
    public List<FilmDto> rechercher(@RequestParam(defaultValue = "") String titre) {
        return films.findByTitreContainingIgnoreCaseOrderByTitre(titre).stream().map(FilmController::versDto).toList();
    }

    private static FilmDto versDto(Film f) {
        return new FilmDto(f.getId(), f.getTitre(), f.getAnneeSortie(),
                f.getClassification() == null ? null : f.getClassification().name(),
                f.getLangue().getNom(),
                f.getCategories().stream().map(Categorie::getNom).sorted().toList(),
                f.getActeurs().stream().map(a -> a.getPrenom() + " " + a.getNom()).sorted().toList());
    }
}
