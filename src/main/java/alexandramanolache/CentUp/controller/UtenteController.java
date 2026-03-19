package alexandramanolache.CentUp.controller;

import alexandramanolache.CentUp.dto.UtenteDTO;
import alexandramanolache.CentUp.entities.Utente;
import alexandramanolache.CentUp.repository.UtenteRepository;
import alexandramanolache.CentUp.services.UtenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/utenti")
public class UtenteController {

    @Autowired
    private UtenteService utenteService;

    @Autowired
    private UtenteRepository utenteRepository;

    @PostMapping("/registrati")
    public ResponseEntity<UtenteDTO> registraUtente(@RequestBody Utente nuovoUtente) {
        UtenteDTO utenteRegistrato = utenteService.registraUtente(nuovoUtente);
        return new ResponseEntity<>(utenteRegistrato, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public Utente getUtente(@PathVariable("id") Long id) {
        return utenteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utente non trovato"));
    }
}