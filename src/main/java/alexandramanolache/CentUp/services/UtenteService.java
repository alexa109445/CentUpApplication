package alexandramanolache.CentUp.services;

import alexandramanolache.CentUp.dto.UtenteDTO;
import alexandramanolache.CentUp.entities.Utente;
import alexandramanolache.CentUp.exception.EmailGiaEsistenteException;
import alexandramanolache.CentUp.repository.UtenteRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UtenteService {
    private final UtenteRepository utenteRepository;
    private final PasswordEncoder passwordEncoder;

    public UtenteService(UtenteRepository utenteRepository, PasswordEncoder passwordEncoder) {
        this.utenteRepository = utenteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UtenteDTO registraUtente(Utente nuovoUtente) {
        if (utenteRepository.existsByEmail(nuovoUtente.getEmail())) {
            throw new EmailGiaEsistenteException("L'indirizzo email " + nuovoUtente.getEmail() + " è già stata registrata.");
        }

        String passwordCifrata = passwordEncoder.encode(nuovoUtente.getPassword());
        nuovoUtente.setPassword(passwordCifrata);

        //se l'utente ha una email non registrata procedo a salvare l'utente nel DB
        Utente utenteSalvato = utenteRepository.save(nuovoUtente);

        UtenteDTO pacchettoSicuro = new UtenteDTO();
        pacchettoSicuro.setId(utenteSalvato.getId());
        pacchettoSicuro.setNome(utenteSalvato.getNome());
        pacchettoSicuro.setCognome(utenteSalvato.getCognome());
        pacchettoSicuro.setEmail(utenteSalvato.getEmail());
        pacchettoSicuro.setNumeroDiTelefono(utenteSalvato.getNumeroDiTelefono());
        pacchettoSicuro.setNumeroDiTelefono(utenteSalvato.getNumeroDiTelefono());
        pacchettoSicuro.setSaldoSalvadanaio(utenteSalvato.getSaldoSalvadanaio());

        return pacchettoSicuro;
    }
}
