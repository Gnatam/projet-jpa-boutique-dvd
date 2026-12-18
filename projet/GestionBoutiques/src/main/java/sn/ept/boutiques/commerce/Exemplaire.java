package sn.ept.boutiques.commerce;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import sn.ept.boutiques.catalogue.Film;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;
import sn.ept.boutiques.reseau.Boutique;

import java.time.LocalDate;

/** Copie physique d'un film détenue par une boutique (ancienne table inventory). */
@Entity
@Table(name = "exemplaire", catalog = Schemas.COMMERCE,
        uniqueConstraints = @UniqueConstraint(name = "uk_exemplaire_code_barre", columnNames = "code_barre"),
        indexes = @Index(name = "idx_exemplaire_boutique_film", columnList = "boutique_id, film_id"))
public class Exemplaire extends EntiteDeBase {

    @Column(name = "code_barre", nullable = false, length = 30)
    private String codeBarre;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "film_id", nullable = false, foreignKey = @ForeignKey(name = "fk_exemplaire_film"))
    private Film film;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false, foreignKey = @ForeignKey(name = "fk_exemplaire_boutique"))
    private Boutique boutique;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 15)
    private EtatExemplaire etat = EtatExemplaire.BON;

    @Column(name = "date_acquisition")
    private LocalDate dateAcquisition;

    public String getCodeBarre() { return codeBarre; }
    public void setCodeBarre(String codeBarre) { this.codeBarre = codeBarre; }
    public Film getFilm() { return film; }
    public void setFilm(Film film) { this.film = film; }
    public Boutique getBoutique() { return boutique; }
    public void setBoutique(Boutique boutique) { this.boutique = boutique; }
    public EtatExemplaire getEtat() { return etat; }
    public void setEtat(EtatExemplaire etat) { this.etat = etat; }
    public LocalDate getDateAcquisition() { return dateAcquisition; }
    public void setDateAcquisition(LocalDate dateAcquisition) { this.dateAcquisition = dateAcquisition; }
}
