package sn.ept.boutiques.catalogue;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * Film du catalogue commun à toutes les boutiques.
 * Les prix et durées de location ne sont plus ici : ils dépendent de la boutique (voir commerce.Tarif).
 */
@Entity
@Table(name = "film", catalog = Schemas.CATALOGUE,
        indexes = @Index(name = "idx_film_titre", columnList = "titre"))
public class Film extends EntiteDeBase {

    @Column(nullable = false, length = 200)
    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "annee_sortie")
    private Short anneeSortie;

    @Column(name = "duree_minutes")
    private Integer dureeMinutes;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(length = 10)
    private Classification classification;

    /** Coût de remplacement de référence en cas de perte d'un exemplaire. */
    @Column(name = "cout_remplacement", nullable = false, precision = 8, scale = 2)
    private BigDecimal coutRemplacement;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "langue_id", nullable = false, foreignKey = @ForeignKey(name = "fk_film_langue"))
    private Langue langue;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "langue_originale_id", foreignKey = @ForeignKey(name = "fk_film_langue_originale"))
    private Langue langueOriginale;

    @ManyToMany
    @JoinTable(name = "film_categorie", catalog = Schemas.CATALOGUE,
            joinColumns = @JoinColumn(name = "film_id", foreignKey = @ForeignKey(name = "fk_fc_film")),
            inverseJoinColumns = @JoinColumn(name = "categorie_id", foreignKey = @ForeignKey(name = "fk_fc_categorie")))
    private Set<Categorie> categories = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "film_acteur", catalog = Schemas.CATALOGUE,
            joinColumns = @JoinColumn(name = "film_id", foreignKey = @ForeignKey(name = "fk_fa_film")),
            inverseJoinColumns = @JoinColumn(name = "acteur_id", foreignKey = @ForeignKey(name = "fk_fa_acteur")))
    private Set<Acteur> acteurs = new HashSet<>();

    @ElementCollection
    @CollectionTable(name = "film_bonus", catalog = Schemas.CATALOGUE,
            joinColumns = @JoinColumn(name = "film_id", foreignKey = @ForeignKey(name = "fk_fb_film")))
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(name = "bonus", length = 20, nullable = false)
    private Set<Bonus> bonus = new HashSet<>();

    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Short getAnneeSortie() { return anneeSortie; }
    public void setAnneeSortie(Short anneeSortie) { this.anneeSortie = anneeSortie; }
    public Integer getDureeMinutes() { return dureeMinutes; }
    public void setDureeMinutes(Integer dureeMinutes) { this.dureeMinutes = dureeMinutes; }
    public Classification getClassification() { return classification; }
    public void setClassification(Classification classification) { this.classification = classification; }
    public BigDecimal getCoutRemplacement() { return coutRemplacement; }
    public void setCoutRemplacement(BigDecimal coutRemplacement) { this.coutRemplacement = coutRemplacement; }
    public Langue getLangue() { return langue; }
    public void setLangue(Langue langue) { this.langue = langue; }
    public Langue getLangueOriginale() { return langueOriginale; }
    public void setLangueOriginale(Langue langueOriginale) { this.langueOriginale = langueOriginale; }
    public Set<Categorie> getCategories() { return categories; }
    public Set<Acteur> getActeurs() { return acteurs; }
    public Set<Bonus> getBonus() { return bonus; }
}
