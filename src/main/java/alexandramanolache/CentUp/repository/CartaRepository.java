package alexandramanolache.CentUp.repository;

import alexandramanolache.CentUp.entities.Carta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartaRepository extends JpaRepository<Carta, Long> {
    List<Carta> findByUtenteId(Long utenteId);
}
