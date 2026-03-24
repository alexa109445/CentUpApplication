package alexandramanolache.CentUp.repository;


import alexandramanolache.CentUp.entities.Utente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UtenteRepository extends JpaRepository<Utente, Long> {

    //trovo utente dalla sua email
    Optional<Utente> findByEmail(String email);

    //trovo un utente dal suo numero di telefono
    Optional<Utente> findByNumeroDiTelefono(String numeroDiTelefono);

    //verifico se un email esiste già nel DB
    boolean existsByEmail(String email);

    Utente findByEmailAndPassword(String email, String password);
}
