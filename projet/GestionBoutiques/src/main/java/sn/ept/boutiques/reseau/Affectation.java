package sn.ept.boutiques.reseau;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import sn.ept.boutiques.commun.EntiteDeBase;
import sn.ept.boutiques.commun.Schemas;

import java.time.LocalDate;

/**
 * Association datée Employé - Boutique - Rôle.
 * Permet : un employé dans plusieurs boutiques, l'historique des mutations,
 * et la désignation du gérant sans clé circulaire.
 */
@Entity
@Table(name = "affectation", catalog = Schemas.RESEAU,
        uniqueConstraints = @UniqueConstraint(name = "uk_affectation",
                columnNames = {"employe_id", "boutique_id", "role", "date_debut"}))
public class Affectation extends EntiteDeBase {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employe_id", nullable = false, foreignKey = @ForeignKey(name = "fk_affectation_employe"))
    private Employe employe;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false, foreignKey = @ForeignKey(name = "fk_affectation_boutique"))
    private Boutique boutique;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR)
    @Column(nullable = false, length = 15)
    private RoleEmploye role;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    /** null = affectation en cours. */
    @Column(name = "date_fin")
    private LocalDate dateFin;

    public Employe getEmploye() { return employe; }
    public void setEmploye(Employe employe) { this.employe = employe; }
    public Boutique getBoutique() { return boutique; }
    public void setBoutique(Boutique boutique) { this.boutique = boutique; }
    public RoleEmploye getRole() { return role; }
    public void setRole(RoleEmploye role) { this.role = role; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
}
