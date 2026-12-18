package sn.ept.boutiques.catalogue;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ActeurRepository extends JpaRepository<Acteur, Long> {
    List<Acteur> findAllByOrderByNomAscPrenomAsc();
}
