package sn.ept.boutiques.commerce;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {
    Optional<Client> findByNumeroCarte(String numeroCarte);
}
