package sn.ept.boutiques.web;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import sn.ept.boutiques.commerce.ExemplaireRepository;
import sn.ept.boutiques.commerce.PaiementRepository;
import sn.ept.boutiques.reseau.AffectationRepository;
import sn.ept.boutiques.reseau.Boutique;
import sn.ept.boutiques.reseau.BoutiqueRepository;

import java.util.List;

@RestController
@RequestMapping("/api/boutiques")
public class BoutiqueController {

    private final BoutiqueRepository boutiques;
    private final AffectationRepository affectations;
    private final PaiementRepository paiements;
    private final ExemplaireRepository exemplaires;

    public BoutiqueController(BoutiqueRepository boutiques, AffectationRepository affectations,
                              PaiementRepository paiements, ExemplaireRepository exemplaires) {
        this.boutiques = boutiques;
        this.affectations = affectations;
        this.paiements = paiements;
        this.exemplaires = exemplaires;
    }

    @GetMapping
    @Transactional(readOnly = true)
    public List<BoutiqueDto> lister() {
        return boutiques.findByActiveTrueOrderByNom().stream().map(this::versDto).toList();
    }

    @GetMapping("/chiffre-affaires")
    public List<ChiffreAffairesDto> chiffreAffaires() {
        return paiements.chiffreAffairesParBoutique();
    }

    /** Nombre d'exemplaires d'un film disponibles dans une boutique. */
    @GetMapping("/{boutiqueId}/films/{filmId}/disponibles")
    public int disponibles(@PathVariable Long boutiqueId, @PathVariable Long filmId) {
        return exemplaires.findDisponibles(filmId, boutiqueId).size();
    }

    private BoutiqueDto versDto(Boutique b) {
        String gerant = affectations.findGerantActuel(b.getId())
                .map(a -> a.getEmploye().getPrenom() + " " + a.getEmploye().getNom()).orElse(null);
        return new BoutiqueDto(b.getId(), b.getCode(), b.getNom(), b.getAdresse().getVille().getNom(),
                b.getAdresse().getVille().getPays().getNom(), gerant);
    }
}
