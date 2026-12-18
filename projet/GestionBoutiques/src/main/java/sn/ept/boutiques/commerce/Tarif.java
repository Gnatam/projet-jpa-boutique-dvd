package sn.ept.boutiques.commerce;

import jakarta.persistence.*;
import sn.ept.boutiques.catalogue.Film;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;
import sn.ept.boutiques.reseau.Boutique;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Prix de location d'un film dans une boutique, sur une période.
 * Dans l'ancien modèle rental_rate et rental_duration étaient figés dans film,
 * donc identiques pour toutes les boutiques et sans historique.
 */
@Entity
@Table(name = "tarif", catalog = Schemas.COMMERCE,
        uniqueConstraints = @UniqueConstraint(name = "uk_tarif_boutique_film_debut",
                columnNames = {"boutique_id", "film_id", "date_debut"}))
public class Tarif extends EntiteDeBase {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false, foreignKey = @ForeignKey(name = "fk_tarif_boutique"))
    private Boutique boutique;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "film_id", nullable = false, foreignKey = @ForeignKey(name = "fk_tarif_film"))
    private Film film;

    @Column(name = "prix_location", nullable = false, precision = 8, scale = 2)
    private BigDecimal prixLocation;

    @Column(name = "duree_jours", nullable = false)
    private Integer dureeJours;

    @Column(name = "penalite_jour", nullable = false, precision = 8, scale = 2)
    private BigDecimal penaliteJour = BigDecimal.ZERO;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin")
    private LocalDate dateFin;

    public Boutique getBoutique() { return boutique; }
    public void setBoutique(Boutique boutique) { this.boutique = boutique; }
    public Film getFilm() { return film; }
    public void setFilm(Film film) { this.film = film; }
    public BigDecimal getPrixLocation() { return prixLocation; }
    public void setPrixLocation(BigDecimal prixLocation) { this.prixLocation = prixLocation; }
    public Integer getDureeJours() { return dureeJours; }
    public void setDureeJours(Integer dureeJours) { this.dureeJours = dureeJours; }
    public BigDecimal getPenaliteJour() { return penaliteJour; }
    public void setPenaliteJour(BigDecimal penaliteJour) { this.penaliteJour = penaliteJour; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
}
