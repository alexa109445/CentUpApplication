package alexandramanolache.CentUp.services;

import alexandramanolache.CentUp.entities.Donazione;
import alexandramanolache.CentUp.entities.EnteBeneficenza;
import alexandramanolache.CentUp.entities.Utente;
import alexandramanolache.CentUp.repository.DonazioneRepository;
import alexandramanolache.CentUp.repository.EnteBeneficenzaRepository;
import alexandramanolache.CentUp.repository.UtenteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class DonazioneService {
    @Autowired
    private UtenteRepository utenteRepository;

    @Autowired
    private EnteBeneficenzaRepository enteRepository;

    @Autowired
    private DonazioneRepository donazioneRepository;

    @Transactional
    public String svuotaSalvadanaio(Long utenteId, Long enteId) {
        //trovo l'utente e l'ente
        Utente utente = utenteRepository.findById(enteId).get();
        EnteBeneficenza ente = enteRepository.findById(enteId).get();

        //salvo il saldo
        BigDecimal importo = utente.getSaldoSalvadanaio();

        //controllo se ci sono i soldi
        if (importo.doubleValue() <= 0) {
            return "Errore: Il salvadanaio è vuoto!";
        }
        
        Donazione d = new Donazione();
        d.setImporto(importo);
        d.setDataDonazione(LocalDateTime.now());
        d.setUtente(utente);
        d.setEnte(ente);

        donazioneRepository.save(d);

        //azzero il saldo dell'utente e salvo la modifica
        utente.setSaldoSalvadanaio(BigDecimal.ZERO);
        utenteRepository.save(utente);
        return "Donazione effettuata!";
    }
}
