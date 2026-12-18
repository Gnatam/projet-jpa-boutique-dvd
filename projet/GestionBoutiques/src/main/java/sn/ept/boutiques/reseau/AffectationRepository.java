package sn.ept.boutiques.reseau;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface AffectationRepository extends JpaRepository<Affectation, Long> {
    @Query("""
            SELECT a FROM Affectation a JOIN FETCH a.employe
            WHERE a.boutique.id = :boutiqueId AND a.role = sn.ept.boutiques.reseau.RoleEmploye.GERANT
              AND a.dateFin IS NULL""")
    Optional<Affectation> findGerantActuel(@Param("boutiqueId") Long boutiqueId);
}
