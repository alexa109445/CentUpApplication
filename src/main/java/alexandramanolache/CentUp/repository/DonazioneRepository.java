package alexandramanolache.CentUp.repository;

import alexandramanolache.CentUp.entities.Donazione;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DonazioneRepository extends JpaRepository<Donazione, Long> {
}
