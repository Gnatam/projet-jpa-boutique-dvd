package sn.ept.boutiques.reseau;

import jakarta.persistence.*;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;

import java.math.BigDecimal;

/**
 * Adresse postale. Le téléphone n'est plus ici (il appartient à la personne ou à la boutique)
 * et la localisation GEOMETRY NOT NULL est remplacée par une latitude/longitude facultatives.
 */
@Entity
@Table(name = "adresse", catalog = Schemas.RESEAU)
public class Adresse extends EntiteDeBase {

    @Column(nullable = false, length = 120)
    private String ligne1;

    @Column(length = 120)
    private String ligne2;

    @Column(length = 60)
    private String quartier;

    @Column(name = "code_postal", length = 15)
    private String codePostal;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ville_id", nullable = false, foreignKey = @ForeignKey(name = "fk_adresse_ville"))
    private Ville ville;

    @Column(precision = 9, scale = 6)
    private BigDecimal latitude;

    @Column(precision = 9, scale = 6)
    private BigDecimal longitude;

    public String getLigne1() { return ligne1; }
    public void setLigne1(String ligne1) { this.ligne1 = ligne1; }
    public String getLigne2() { return ligne2; }
    public void setLigne2(String ligne2) { this.ligne2 = ligne2; }
    public String getQuartier() { return quartier; }
    public void setQuartier(String quartier) { this.quartier = quartier; }
    public String getCodePostal() { return codePostal; }
    public void setCodePostal(String codePostal) { this.codePostal = codePostal; }
    public Ville getVille() { return ville; }
    public void setVille(Ville ville) { this.ville = ville; }
    public BigDecimal getLatitude() { return latitude; }
    public void setLatitude(BigDecimal latitude) { this.latitude = latitude; }
    public BigDecimal getLongitude() { return longitude; }
    public void setLongitude(BigDecimal longitude) { this.longitude = longitude; }
}
