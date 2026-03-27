package alexandramanolache.CentUp.controller;

import alexandramanolache.CentUp.dto.*;
import alexandramanolache.CentUp.entities.Utente;
import alexandramanolache.CentUp.repository.CartaRepository;
import alexandramanolache.CentUp.repository.UtenteRepository;
import alexandramanolache.CentUp.services.UtenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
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
        Utente utente = utenteRepository.findById(id).orElseThrow(() -> new RuntimeException("Utente non trovato"));


        BigDecimal nuovoSaldo = utente.getSaldoSalvadanaio().add(payload.getImporto());
        utente.setSaldoSalvadanaio(nuovoSaldo);
        return utenteRepository.save(utente);
    }

    @PostMapping("/login")
    public UtenteDTO effettuaLogin(@RequestBody LoginDTO payload) {
        UtenteDTO utenteLoggato = utenteService.login(payload.getEmail(), payload.getPassword());

        if (utenteLoggato == null) {
            throw new RuntimeException("Email o password errati");
        }

        return utenteLoggato;
    }

    @PostMapping("")
    public UtenteDTO registraTutto(@RequestBody RegistrazioneDTO dati) {
        Utente u = new Utente();
        u.setEmail(dati.getEmail());
        u.setPassword(dati.getPassword());
        u.setNome(dati.getNome());
        u.setCognome(dati.getCognome());
        u.setNumeroDiTelefono(dati.getTelefono());

        return utenteService.registraUtente(u);
    }

    @PutMapping("/{id}/obiettivo")
    public UtenteDTO aggiornaObiettivo(@PathVariable Long id, @RequestBody AggiornaObiettivoDTO payload) {
        return utenteService.aggiornaObiettivo(id, payload.getObiettivoValore(), payload.getObiettivoNome(), payload.getObiettivoIcona());
    }

    @PutMapping("/{id}/saldo")
    public UtenteDTO aggiornaSaldo(@PathVariable Long id, @RequestParam BigDecimal nuovoSaldo) {
        return utenteService.aggiornaSaldo(id, nuovoSaldo);
    }

}