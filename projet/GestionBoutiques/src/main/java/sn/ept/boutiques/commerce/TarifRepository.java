package sn.ept.boutiques.commerce;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface TarifRepository extends JpaRepository<Tarif, Long> {
    @Query("""
            SELECT t FROM Tarif t WHERE t.boutique.id = :boutiqueId AND t.film.id = :filmId
              AND t.dateDebut <= CURRENT_DATE AND (t.dateFin IS NULL OR t.dateFin >= CURRENT_DATE)""")
    Optional<Tarif> findTarifEnVigueur(@Param("boutiqueId") Long boutiqueId, @Param("filmId") Long filmId);
}
