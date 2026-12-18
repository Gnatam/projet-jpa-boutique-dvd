package sn.ept.boutiques.catalogue;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Long> {
    List<Film> findByTitreContainingIgnoreCaseOrderByTitre(String titre);
}
