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

/**
 * Paiement encaissé par une boutique. Le chiffre d'affaires par boutique se calcule
 * directement sur boutique_id, sans passer par rental -> inventory -> store.
 */
@Entity
@Table(name = "paiement", catalog = Schemas.COMMERCE, indexes = {
        @Index(name = "idx_paiement_boutique_date", columnList = "boutique_id, date_paiement"),
        @Index(name = "idx_paiement_client", columnList = "client_id")})
public class Paiement extends EntiteDeBase {

    /** Facultatif : un paiement peut concerner une pénalité ou un remboursement hors location. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id", foreignKey = @ForeignKey(name = "fk_paiement_location"))
    private Location location;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false, foreignKey = @ForeignKey(name = "fk_paiement_client"))
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false, foreignKey = @ForeignKey(name = "fk_paiement_boutique"))
    private Boutique boutique;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employe_id", nullable = false, foreignKey = @ForeignKey(name = "fk_paiement_employe"))
    private Employe employe;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal montant;

    @Column(name = "date_paiement", nullable = false)
    private LocalDateTime datePaiement;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 20)
    private ModePaiement mode;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 20)
    private TypePaiement type = TypePaiement.LOCATION;

    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
    public Boutique getBoutique() { return boutique; }
    public void setBoutique(Boutique boutique) { this.boutique = boutique; }
    public Employe getEmploye() { return employe; }
    public void setEmploye(Employe employe) { this.employe = employe; }
    public BigDecimal getMontant() { return montant; }
    public void setMontant(BigDecimal montant) { this.montant = montant; }
    public LocalDateTime getDatePaiement() { return datePaiement; }
    public void setDatePaiement(LocalDateTime datePaiement) { this.datePaiement = datePaiement; }
    public ModePaiement getMode() { return mode; }
    public void setMode(ModePaiement mode) { this.mode = mode; }
    public TypePaiement getType() { return type; }
    public void setType(TypePaiement type) { this.type = type; }
}
