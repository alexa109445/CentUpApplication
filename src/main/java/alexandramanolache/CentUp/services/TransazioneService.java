package alexandramanolache.CentUp.services;

import alexandramanolache.CentUp.dto.TransazioniDTO;
import alexandramanolache.CentUp.entities.MetodoPagamento;
import alexandramanolache.CentUp.entities.Transazione;
import alexandramanolache.CentUp.entities.Utente;
import alexandramanolache.CentUp.repository.MetodoPagamentoRepository;
import alexandramanolache.CentUp.repository.TransazioneRepository;
import alexandramanolache.CentUp.repository.UtenteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Service
public class TransazioneService {

    @Autowired
    private TransazioneRepository transazioneRepository;

    @Autowired
    private MetodoPagamentoRepository metodoPagamentoRepository;

    @Autowired
    private UtenteRepository utenteRepository;

    @Transactional
    public TransazioniDTO registraTransazione(Long metodoId, String descrizione, BigDecimal importo) {

        MetodoPagamento mp = metodoPagamentoRepository.findById(metodoId)
                .orElseThrow(() -> new RuntimeException("Metodo di pagamento non trovato"));

        BigDecimal importoArrotondato = importo.setScale(0, RoundingMode.CEILING);
        BigDecimal arrotondamento = importoArrotondato.subtract(importo);

        Transazione t = new Transazione();
        t.setDescrizione(descrizione);
        t.setImporto(importo);
        t.setArrotondamento(arrotondamento);
        t.setDataTransazione(LocalDateTime.now());
        t.setMetodoPagamento(mp);

        Utente utente = mp.getUtente();
        if (utente.getSaldoSalvadanaio() == null) {
            utente.setSaldoSalvadanaio(BigDecimal.ZERO);
        }

        BigDecimal nuovoSaldo = utente.getSaldoSalvadanaio().add(arrotondamento);
        utente.setSaldoSalvadanaio(nuovoSaldo);

        utenteRepository.save(utente);
        transazioneRepository.save(t);

        TransazioniDTO dto = new TransazioniDTO();
        dto.setId(t.getId());
        dto.setDescrizione(t.getDescrizione());
        dto.setImporto(t.getImporto());
        dto.setArrotondamento(t.getArrotondamento());
        dto.setDataTransazione(t.getDataTransazione());
        dto.setNuovoSaldoUtente(nuovoSaldo);

        return dto;
    }
}