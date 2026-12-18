package sn.ept.boutiques.commerce;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;
import sn.ept.boutiques.reseau.Boutique;
import sn.ept.boutiques.reseau.Employe;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Location d'un exemplaire (ancienne table rental).
 * La boutique est conservée explicitement : c'est la boutique où l'opération a eu lieu,
 * ce qui reste vrai même si l'exemplaire est transféré ensuite dans une autre boutique.
 */
@Entity
@Table(name = "location", catalog = Schemas.COMMERCE, indexes = {
        @Index(name = "idx_location_client", columnList = "client_id"),
        @Index(name = "idx_location_boutique_date", columnList = "boutique_id, date_location"),
        @Index(name = "idx_location_statut", columnList = "statut")})
public class Location extends EntiteDeBase {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "exemplaire_id", nullable = false, foreignKey = @ForeignKey(name = "fk_location_exemplaire"))
    private Exemplaire exemplaire;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false, foreignKey = @ForeignKey(name = "fk_location_client"))
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false, foreignKey = @ForeignKey(name = "fk_location_boutique"))
    private Boutique boutique;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employe_id", nullable = false, foreignKey = @ForeignKey(name = "fk_location_employe"))
    private Employe employe;

    @Column(name = "date_location", nullable = false)
    private LocalDateTime dateLocation;

    @Column(name = "date_retour_prevue", nullable = false)
    private LocalDateTime dateRetourPrevue;

    @Column(name = "date_retour")
    private LocalDateTime dateRetour;

    /** Prix figé au moment de la location (le tarif peut changer ensuite). */
    @Column(name = "prix_applique", nullable = false, precision = 8, scale = 2)
    private BigDecimal prixApplique;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 15)
    private StatutLocation statut = StatutLocation.EN_COURS;

    @OneToMany(mappedBy = "location")
    private List<Paiement> paiements = new ArrayList<>();

    public Exemplaire getExemplaire() { return exemplaire; }
    public void setExemplaire(Exemplaire exemplaire) { this.exemplaire = exemplaire; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public Boutique getBoutique() { return boutique; }
    public void setBoutique(Boutique boutique) { this.boutique = boutique; }
    public Employe getEmploye() { return employe; }
    public void setEmploye(Employe employe) { this.employe = employe; }
    public LocalDateTime getDateLocation() { return dateLocation; }
    public void setDateLocation(LocalDateTime dateLocation) { this.dateLocation = dateLocation; }
    public LocalDateTime getDateRetourPrevue() { return dateRetourPrevue; }
    public void setDateRetourPrevue(LocalDateTime dateRetourPrevue) { this.dateRetourPrevue = dateRetourPrevue; }
    public LocalDateTime getDateRetour() { return dateRetour; }
    public void setDateRetour(LocalDateTime dateRetour) { this.dateRetour = dateRetour; }
    public BigDecimal getPrixApplique() { return prixApplique; }
    public void setPrixApplique(BigDecimal prixApplique) { this.prixApplique = prixApplique; }
    public StatutLocation getStatut() { return statut; }
    public void setStatut(StatutLocation statut) { this.statut = statut; }
    public List<Paiement> getPaiements() { return paiements; }
}
