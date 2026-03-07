package alexandramanolache.CentUp.controller;

import alexandramanolache.CentUp.dto.UtenteDTO;
import alexandramanolache.CentUp.entities.Utente;
import alexandramanolache.CentUp.services.UtenteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/utenti")
public class UtenteController {
    private final UtenteService utenteService;

    public UtenteController(UtenteService utenteService) {
        this.utenteService = utenteService;
    }

    @PostMapping("/registrati")
    public ResponseEntity<UtenteDTO> registraUtente(@RequestBody Utente nuovoUtente) {
        UtenteDTO utenteRegistrato = utenteService.registraUtente(nuovoUtente);
        return new ResponseEntity<>(utenteRegistrato, HttpStatus.CREATED);
    }

}
