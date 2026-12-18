package sn.ept.boutiques.catalogue;

import jakarta.persistence.*;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;

@Entity
@Table(name = "acteur", catalog = Schemas.CATALOGUE,
        indexes = @Index(name = "idx_acteur_nom", columnList = "nom"))
public class Acteur extends EntiteDeBase {

    @Column(nullable = false, length = 60)
    private String prenom;

    @Column(nullable = false, length = 60)
    private String nom;

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
}
