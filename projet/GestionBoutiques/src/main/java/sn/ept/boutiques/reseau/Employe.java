package sn.ept.boutiques.reseau;

import jakarta.persistence.*;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;

import java.util.ArrayList;
import java.util.List;

/**
 * Employé du réseau. Il n'est plus rattaché en dur à une seule boutique :
 * ses rattachements (éventuellement multiples et datés) sont des Affectations.
 */
@Entity
@Table(name = "employe", catalog = Schemas.RESEAU, uniqueConstraints = {
        @UniqueConstraint(name = "uk_employe_matricule", columnNames = "matricule"),
        @UniqueConstraint(name = "uk_employe_login", columnNames = "login"),
        @UniqueConstraint(name = "uk_employe_email", columnNames = "email")})
public class Employe extends EntiteDeBase {

    @Column(nullable = false, length = 20)
    private String matricule;

    @Column(nullable = false, length = 60)
    private String prenom;

    @Column(nullable = false, length = 60)
    private String nom;

    @Column(length = 120)
    private String email;

    @Column(length = 25)
    private String telephone;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "adresse_id", foreignKey = @ForeignKey(name = "fk_employe_adresse"))
    private Adresse adresse;

    @Column(nullable = false, length = 50)
    private String login;

    /** Empreinte BCrypt/Argon2 (60 à 100 caractères) au lieu d'un VARCHAR(40) type SHA-1. */
    @Column(name = "mot_de_passe_hash", length = 100)
    private String motDePasseHash;

    /** Chemin ou URL de la photo : le binaire n'est plus stocké dans la table (ancien BLOB). */
    @Column(name = "photo_url", length = 255)
    private String photoUrl;

    @Column(nullable = false)
    private boolean actif = true;

    @OneToMany(mappedBy = "employe")
    private List<Affectation> affectations = new ArrayList<>();

    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }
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
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    public String getMotDePasseHash() { return motDePasseHash; }
    public void setMotDePasseHash(String motDePasseHash) { this.motDePasseHash = motDePasseHash; }
    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }
    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }
    public List<Affectation> getAffectations() { return affectations; }
}
