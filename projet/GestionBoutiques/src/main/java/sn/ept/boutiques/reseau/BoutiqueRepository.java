package sn.ept.boutiques.reseau;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BoutiqueRepository extends JpaRepository<Boutique, Long> {
    Optional<Boutique> findByCode(String code);
    List<Boutique> findByActiveTrueOrderByNom();
}
