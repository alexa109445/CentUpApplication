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
        Utente utente = utenteRepository.findById(utenteId).orElseThrow();
        EnteBeneficenza ente = enteRepository.findById(enteId).orElseThrow();

        BigDecimal importo = utente.getSaldoSalvadanaio();

        Donazione d = new Donazione();
        d.setImporto(importo);
        d.setDataDonazione(LocalDateTime.now());
        d.setUtente(utente);
        d.setEnte(ente);
        donazioneRepository.save(d);

        utente.setSaldoSalvadanaio(BigDecimal.ZERO);
        utenteRepository.save(utente);

        return "Donazione effettuata!";
    }
}