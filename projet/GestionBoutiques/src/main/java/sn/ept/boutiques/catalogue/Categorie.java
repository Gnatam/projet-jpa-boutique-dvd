package sn.ept.boutiques.catalogue;

import jakarta.persistence.*;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;

@Entity
@Table(name = "categorie", catalog = Schemas.CATALOGUE,
        uniqueConstraints = @UniqueConstraint(name = "uk_categorie_nom", columnNames = "nom"))
public class Categorie extends EntiteDeBase {

    @Column(nullable = false, length = 50)
    private String nom;

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
}
