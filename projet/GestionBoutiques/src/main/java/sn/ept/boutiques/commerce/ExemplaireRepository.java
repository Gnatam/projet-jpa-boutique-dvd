package sn.ept.boutiques.commerce;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ExemplaireRepository extends JpaRepository<Exemplaire, Long> {
    /** Exemplaires d'un film disponibles dans une boutique (remplace stock.film_in_stock). */
    @Query("""
            SELECT e FROM Exemplaire e
            WHERE e.film.id = :filmId AND e.boutique.id = :boutiqueId
              AND e.etat NOT IN (sn.ept.boutiques.commerce.EtatExemplaire.PERDU, sn.ept.boutiques.commerce.EtatExemplaire.RETIRE)
              AND NOT EXISTS (SELECT 1 FROM Location l WHERE l.exemplaire = e AND l.dateRetour IS NULL)""")
    List<Exemplaire> findDisponibles(@Param("filmId") Long filmId, @Param("boutiqueId") Long boutiqueId);
}
