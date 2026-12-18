package sn.ept.boutiques.reseau;

import jakarta.persistence.*;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Une boutique du réseau. Plus de colonne manager_staff_id : le gérant est une Affectation
 * de rôle GERANT, ce qui supprime la dépendance circulaire store <-> staff.
 */
@Entity
@Table(name = "boutique", catalog = Schemas.RESEAU,
        uniqueConstraints = @UniqueConstraint(name = "uk_boutique_code", columnNames = "code"))
public class Boutique extends EntiteDeBase {

    @Column(nullable = false, length = 10)
    private String code;

    @Column(nullable = false, length = 100)
    private String nom;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "adresse_id", nullable = false, foreignKey = @ForeignKey(name = "fk_boutique_adresse"))
    private Adresse adresse;

    @Column(length = 25)
    private String telephone;

    @Column(length = 120)
    private String email;

    @Column(name = "date_ouverture")
    private LocalDate dateOuverture;

    @Column(nullable = false)
    private boolean active = true;

    @OneToMany(mappedBy = "boutique")
    private List<Affectation> affectations = new ArrayList<>();

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public Adresse getAdresse() { return adresse; }
    public void setAdresse(Adresse adresse) { this.adresse = adresse; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public LocalDate getDateOuverture() { return dateOuverture; }
    public void setDateOuverture(LocalDate dateOuverture) { this.dateOuverture = dateOuverture; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public List<Affectation> getAffectations() { return affectations; }
}
