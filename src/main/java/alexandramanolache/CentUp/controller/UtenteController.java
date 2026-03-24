package alexandramanolache.CentUp.controller;

import alexandramanolache.CentUp.dto.ImportoDTO;
import alexandramanolache.CentUp.dto.LoginDTO;
import alexandramanolache.CentUp.dto.RegistrazioneDTO;
import alexandramanolache.CentUp.entities.Utente;
import alexandramanolache.CentUp.repository.CartaRepository;
import alexandramanolache.CentUp.repository.UtenteRepository;
import alexandramanolache.CentUp.services.UtenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@CrossOrigin
@RequestMapping("/api/utenti")
public class UtenteController {

    @Autowired
    private UtenteService utenteService;

    @Autowired
    private UtenteRepository utenteRepository;

    @Autowired
    private CartaRepository cartaRepository;

    @GetMapping("/{id}")
    public Utente getUtente(@PathVariable("id") Long id) {
        return utenteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));
    }

    @PutMapping("/{id}/aggiungi-saldo")
    public Utente aggiungiSaldo(@PathVariable Long id, @RequestBody ImportoDTO payload) {
        Utente utente = utenteRepository.findById(id).get();
        BigDecimal nuovoSaldo = utente.getSaldoSalvadanaio().add(payload.getImporto());
        utente.setSaldoSalvadanaio(nuovoSaldo);
        return utenteRepository.save(utente);
    }

    @PostMapping("/login")
    public Utente effettuaLogin(@RequestBody LoginDTO payload) {
        Utente utente = utenteRepository.findByEmailAndPassword(payload.getEmail(), payload.getPassword());

        if (utente == null) {
            throw new RuntimeException("Email o password errati");
        }

        return utente;
    }

    @PostMapping("/registrazione")
    public Utente registraTutto(@RequestBody RegistrazioneDTO dati) {

        Utente u = new Utente();
        u.setEmail(dati.getEmail());
        u.setPassword(dati.getPassword());
        u.setNome(dati.getNome());
        u.setCognome(dati.getCognome());
        u.setNumeroDiTelefono(dati.getNumeroDiTelefono());
        u.setSaldoSalvadanaio(java.math.BigDecimal.ZERO);
        Utente utenteSalvato = utenteRepository.save(u);

        return utenteSalvato;
    }
}