package sn.ept.boutiques.reseau;

import jakarta.persistence.*;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;

@Entity
@Table(name = "ville", catalog = Schemas.RESEAU,
        uniqueConstraints = @UniqueConstraint(name = "uk_ville_nom_pays", columnNames = {"nom", "pays_id"}))
public class Ville extends EntiteDeBase {

    @Column(nullable = false, length = 60)
    private String nom;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pays_id", nullable = false, foreignKey = @ForeignKey(name = "fk_ville_pays"))
    private Pays pays;

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public Pays getPays() { return pays; }
    public void setPays(Pays pays) { this.pays = pays; }
}
