package sn.ept.boutiques.catalogue;

import jakarta.persistence.*;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;

@Entity
@Table(name = "langue", catalog = Schemas.CATALOGUE,
        uniqueConstraints = @UniqueConstraint(name = "uk_langue_code", columnNames = "code"))
public class Langue extends EntiteDeBase {

    /** Code ISO 639-1 (fr, en, wo...). */
    @Column(nullable = false, length = 5)
    private String code;

    @Column(nullable = false, length = 40)
    private String nom;

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
}
