package sn.ept.boutiques.commerce;

import jakarta.persistence.*;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;
import sn.ept.boutiques.reseau.Adresse;
import sn.ept.boutiques.reseau.Boutique;

import java.time.LocalDate;

/**
 * Client du réseau : une carte unique valable dans toutes les boutiques.
 * boutiqueInscription indique seulement où la carte a été créée (ce n'est plus une appartenance exclusive).
 */
@Entity
@Table(name = "client", catalog = Schemas.COMMERCE, uniqueConstraints = {
        @UniqueConstraint(name = "uk_client_carte", columnNames = "numero_carte"),
        @UniqueConstraint(name = "uk_client_email", columnNames = "email")},
        indexes = @Index(name = "idx_client_nom", columnList = "nom"))
public class Client extends EntiteDeBase {

    @Column(name = "numero_carte", nullable = false, length = 20)
    private String numeroCarte;

    @Column(nullable = false, length = 60)
    private String prenom;

    @Column(nullable = false, length = 60)
    private String nom;

    @Column(length = 120)
    private String email;

    @Column(length = 25)
    private String telephone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "adresse_id", foreignKey = @ForeignKey(name = "fk_client_adresse"))
    private Adresse adresse;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_inscription_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_client_boutique_inscription"))
    private Boutique boutiqueInscription;

    @Column(name = "date_inscription", nullable = false)
    private LocalDate dateInscription;

    @Column(nullable = false)
    private boolean actif = true;

    public String getNumeroCarte() { return numeroCarte; }
    public void setNumeroCarte(String numeroCarte) { this.numeroCarte = numeroCarte; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public Adresse getAdresse() { return adresse; }
    public void setAdresse(Adresse adresse) { this.adresse = adresse; }
    public Boutique getBoutiqueInscription() { return boutiqueInscription; }
    public void setBoutiqueInscription(Boutique boutiqueInscription) { this.boutiqueInscription = boutiqueInscription; }
    public LocalDate getDateInscription() { return dateInscription; }
    public void setDateInscription(LocalDate dateInscription) { this.dateInscription = dateInscription; }
    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }
}
