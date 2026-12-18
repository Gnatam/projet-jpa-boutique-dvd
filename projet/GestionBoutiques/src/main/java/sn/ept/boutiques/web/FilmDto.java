package sn.ept.boutiques.web;

import java.util.List;

public record FilmDto(Long id, String titre, Short annee, String classification, String langue,
                      List<String> categories, List<String> acteurs) {
}
