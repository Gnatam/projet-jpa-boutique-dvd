package sn.ept.boutiques.reseau;

import jakarta.persistence.*;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;

@Entity
@Table(name = "pays", catalog = Schemas.RESEAU,
        uniqueConstraints = @UniqueConstraint(name = "uk_pays_nom", columnNames = "nom"))
public class Pays extends EntiteDeBase {

    /** Code ISO 3166-1 alpha-2 (SN, FR...). Facultatif : les données migrées n'en ont pas. */
    @Column(name = "code_iso", length = 2)
    private String codeIso;

    @Column(nullable = false, length = 60)
    private String nom;

    public String getCodeIso() { return codeIso; }
    public void setCodeIso(String codeIso) { this.codeIso = codeIso; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
}
