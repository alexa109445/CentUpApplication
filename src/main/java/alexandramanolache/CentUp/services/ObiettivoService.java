package alexandramanolache.CentUp.services;

import alexandramanolache.CentUp.dto.ObiettivoDTO;
import alexandramanolache.CentUp.entities.Obiettivo;
import alexandramanolache.CentUp.entities.Utente;
import alexandramanolache.CentUp.exception.ResourceNotFoundException;
import alexandramanolache.CentUp.repository.ObiettivoRepository;
import alexandramanolache.CentUp.repository.UtenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ObiettivoService {

    @Autowired
    private ObiettivoRepository obiettivoRepository;

    @Autowired
    private UtenteRepository utenteRepository;

    public ObiettivoDTO creaObiettivo(Long utenteId, String nome, BigDecimal importoTarget) {

        // cerco l'utente nel DB
        Utente utente = utenteRepository.findById(utenteId)
                .orElseThrow(() -> new ResourceNotFoundException("Utente non trovato"));

        // creo il nuovo obiettivo e inserisco i dati
        Obiettivo nuovoObiettivo = new Obiettivo();
        nuovoObiettivo.setNome(nome);
        nuovoObiettivo.setImportoTarget(importoTarget);
        nuovoObiettivo.setRaggiunto(false);
        nuovoObiettivo.setUtente(utente);

        // salvo nel DB
        Obiettivo salvato = obiettivoRepository.save(nuovoObiettivo);

        // DTO da restituire al controller
        ObiettivoDTO dto = new ObiettivoDTO();
        dto.setId(salvato.getId());
        dto.setNome(salvato.getNome());
        dto.setImportoTarget(salvato.getImportoTarget());
        dto.setRaggiunto(salvato.isRaggiunto());

        return dto;
    }

    public List<ObiettivoDTO> getObiettiviUtente(Long utenteId) {

        // cerco l'utente per leggere quanti soldi ha nel salvadanaio
        Utente utente = utenteRepository.findById(utenteId)
                .orElseThrow(() -> new ResourceNotFoundException("Utente non trovato"));

        BigDecimal saldoAttuale = utente.getSaldoSalvadanaio();

        // recupero tutti gli obiettivi di questo utente dal DB
        List<Obiettivo> obiettiviDalDb = obiettivoRepository.findByUtenteId(utenteId);

        // preparo una lista vuota per contenere i risultati
        List<ObiettivoDTO> listaRisultati = new ArrayList<>();

        // utilizzo un ciclo for per esaminare tutti gli obiettivi
        for (Obiettivo obj : obiettiviDalDb) {

            // controllo se i soldi che ho nel salvadanaio bastano per il mio obiettivo
            if (obj.isRaggiunto() == false && saldoAttuale.compareTo(obj.getImportoTarget()) >= 0) {
                obj.setRaggiunto(true);
                obiettivoRepository.save(obj); // Salvo l'aggiornamento nel database
            }

            // Trasformo l'entità in un DTO sicuro
            ObiettivoDTO dto = new ObiettivoDTO();
            dto.setId(obj.getId());
            dto.setNome(obj.getNome());
            dto.setImportoTarget(obj.getImportoTarget());
            dto.setRaggiunto(obj.isRaggiunto());

            // Aggiungo il DTO alla lista dei risultati
            listaRisultati.add(dto);
        }

        // Restituisco la lista completa al frontend
        return listaRisultati;
    }
}