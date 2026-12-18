package sn.ept.boutiques.catalogue;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface LangueRepository extends JpaRepository<Langue, Long> {
    Optional<Langue> findByCode(String code);
}
