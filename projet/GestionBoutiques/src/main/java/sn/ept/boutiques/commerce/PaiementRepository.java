package sn.ept.boutiques.commerce;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sn.ept.boutiques.web.ChiffreAffairesDto;
import java.util.List;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {
    /** Chiffre d'affaires par boutique (remplace la vue boutique.sales_by_store). */
    @Query("""
            SELECT new sn.ept.boutiques.web.ChiffreAffairesDto(b.id, b.nom, COALESCE(SUM(p.montant), 0))
            FROM Boutique b LEFT JOIN Paiement p ON p.boutique = b
            GROUP BY b.id, b.nom ORDER BY b.nom""")
    List<ChiffreAffairesDto> chiffreAffairesParBoutique();
}
