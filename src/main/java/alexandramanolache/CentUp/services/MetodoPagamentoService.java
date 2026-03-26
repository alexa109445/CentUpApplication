package alexandramanolache.CentUp.services;

import alexandramanolache.CentUp.dto.MetodoPagamentoDTO;
import alexandramanolache.CentUp.entities.MetodoPagamento;
import alexandramanolache.CentUp.entities.Utente;
import alexandramanolache.CentUp.repository.MetodoPagamentoRepository;
import alexandramanolache.CentUp.repository.UtenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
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

    public void trasferisciSuCarta(Long utenteId, String numeroCarta) {
        Utente utente = utenteRepository.findById(utenteId).orElseThrow();
        BigDecimal importoDaTrasferire = utente.getSaldoSalvadanaio();

        if (importoDaTrasferire != null && importoDaTrasferire.compareTo(BigDecimal.ZERO) > 0) {
            MetodoPagamento cartaTrovata = null;

            for (MetodoPagamento carta : utente.getMetodiPagamento()) {
                if (carta.getUltimeQuattroCifre().equals(numeroCarta)) {
                    cartaTrovata = carta;
                    break;
                }
            }

            if (cartaTrovata == null) {
                cartaTrovata = utente.getMetodiPagamento().get(0);
            }

            if (cartaTrovata.getSaldo() == null) {
                cartaTrovata.setSaldo(BigDecimal.ZERO);
            }

            cartaTrovata.setSaldo(cartaTrovata.getSaldo().add(importoDaTrasferire));
            utente.setSaldoSalvadanaio(BigDecimal.ZERO);

            utenteRepository.save(utente);
        }
    }
}
