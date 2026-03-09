package alexandramanolache.CentUp.repository;

import alexandramanolache.CentUp.entities.MetodoPagamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MetodoPagamentoRepository extends JpaRepository<MetodoPagamento, Long> {
    List<MetodoPagamento> findByUtenteId(Long utenteId);
}
