package alexandramanolache.CentUp.controller;

import alexandramanolache.CentUp.dto.TransazioniDTO;
import alexandramanolache.CentUp.entities.Transazione;
import alexandramanolache.CentUp.repository.TransazioneRepository;
import alexandramanolache.CentUp.services.TransazioneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transazioni")
@CrossOrigin
public class TransazioneController {

    @Autowired
    private TransazioneService transazioneService;

    @Autowired
    private TransazioneRepository transazioneRepository;

    @GetMapping("/utente/{utenteId}")
    public List<Transazione> getCronologia(@PathVariable Long utenteId) {
        return transazioneRepository.findByMetodoPagamentoUtenteIdOrderByIdDesc(utenteId);
    }

    @PostMapping("/{metodoId}")
    public TransazioniDTO creaTransazione(
            @PathVariable Long metodoId,
            @RequestParam String descrizione,
            @RequestParam java.math.BigDecimal importo) {
        return transazioneService.registraTransazione(metodoId, descrizione, importo);
    }
}