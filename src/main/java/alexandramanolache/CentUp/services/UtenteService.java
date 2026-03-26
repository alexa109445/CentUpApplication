package alexandramanolache.CentUp.services;

import alexandramanolache.CentUp.dto.UtenteDTO;
import alexandramanolache.CentUp.entities.Utente;
import alexandramanolache.CentUp.exception.EmailGiaEsistenteException;
import alexandramanolache.CentUp.repository.TransazioneRepository;
import alexandramanolache.CentUp.repository.UtenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class UtenteService {
    private final UtenteRepository utenteRepository;
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private TransazioneRepository transazioneRepository;

    public UtenteService(UtenteRepository utenteRepository, PasswordEncoder passwordEncoder) {
        this.utenteRepository = utenteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UtenteDTO registraUtente(Utente nuovoUtente) {
        if (utenteRepository.existsByEmail(nuovoUtente.getEmail())) {
            throw new EmailGiaEsistenteException("L'indirizzo email " + nuovoUtente.getEmail() + " è già stata registrata.");
        }

        nuovoUtente.setPassword(passwordEncoder.encode(nuovoUtente.getPassword()));

        if (nuovoUtente.getObiettivoValore() == null) nuovoUtente.setObiettivoValore(100.0);
        if (nuovoUtente.getObiettivoNome() == null) nuovoUtente.setObiettivoNome("Risparmio Generico");
        if (nuovoUtente.getObiettivoIcona() == null) nuovoUtente.setObiettivoIcona("bi-piggy-bank-fill");

        Utente utenteSalvato = utenteRepository.save(nuovoUtente);
        return mapToDTO(utenteSalvato);
    }

    public UtenteDTO login(String email, String password) {
        Utente utente = utenteRepository.findByEmail(email).orElse(null);

        if (utente != null && passwordEncoder.matches(password, utente.getPassword())) {
            return mapToDTO(utente);
        }
        return null;
    }

    private UtenteDTO mapToDTO(Utente utente) {
        UtenteDTO dto = new UtenteDTO();
        dto.setId(utente.getId());
        dto.setNome(utente.getNome());
        dto.setCognome(utente.getCognome());
        dto.setEmail(utente.getEmail());
        dto.setNumeroDiTelefono(utente.getNumeroDiTelefono());
        dto.setSaldoSalvadanaio(utente.getSaldoSalvadanaio());
        dto.setObiettivoValore(utente.getObiettivoValore());
        dto.setObiettivoNome(utente.getObiettivoNome());
        dto.setObiettivoIcona(utente.getObiettivoIcona());
        return dto;
    }

    public UtenteDTO aggiornaObiettivo(Long idUtente, Double valore, String nome, String icona) {
        Utente utente = utenteRepository.findById(idUtente).orElseThrow(() -> new RuntimeException("Utente non trovato"));

        utente.setObiettivoValore(valore);
        utente.setObiettivoNome(nome);
        utente.setObiettivoIcona(icona);

        Utente utenteAggiornato = utenteRepository.save(utente);
        return mapToDTO(utenteAggiornato);
    }

    public UtenteDTO aggiornaSaldo(Long id, BigDecimal nuovoSaldo) {
        Utente utente = utenteRepository.findById(id).orElseThrow(() -> new RuntimeException("Utente non trovato"));
        utente.setSaldoSalvadanaio(nuovoSaldo);
        Utente salvato = utenteRepository.save(utente);
        return mapToDTO(salvato);
    }

}