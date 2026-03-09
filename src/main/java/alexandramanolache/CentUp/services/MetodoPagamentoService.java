package alexandramanolache.CentUp.services;

import alexandramanolache.CentUp.dto.MetodoPagamentoDTO;
import alexandramanolache.CentUp.entities.MetodoPagamento;
import alexandramanolache.CentUp.entities.Utente;
import alexandramanolache.CentUp.repository.MetodoPagamentoRepository;
import alexandramanolache.CentUp.repository.UtenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MetodoPagamentoService {
    @Autowired
    private MetodoPagamentoRepository repository;

    @Autowired
    private UtenteRepository utenteRepository;

    public MetodoPagamento salvaMetodoDaDTO(Long utenteId, MetodoPagamentoDTO dto) {
        // Cerco l'utente
        Utente u = utenteRepository.findById(utenteId)
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));

        // creo una nuova entità vuota
        MetodoPagamento metodo = new MetodoPagamento();

        //trasferisco i dati dal DTO all'entità
        metodo.setCircuito(dto.getCircuito());
        metodo.setUltimeQuattroCifre(dto.getUltimeQuattroCifre());
        metodo.setScadenzaMeseAnno(dto.getScadenzaMeseAnno());
        metodo.setTokenCollegamento(dto.getTokenCollegamento());

        // associo l'utente alla carta
        metodo.setUtente(u);

        // salvo nel DB
        return repository.save(metodo);

    }

    public List<MetodoPagamento> getMetodiByUtente(Long utenteId) {
        return repository.findByUtenteId(utenteId);
    }
}
