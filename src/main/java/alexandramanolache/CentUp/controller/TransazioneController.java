package alexandramanolache.CentUp.controller;


import alexandramanolache.CentUp.dto.TransazioniDTO;
import alexandramanolache.CentUp.services.TransazioneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/transazioni")
@CrossOrigin(origins = {"http://localhost:5137"})
public class TransazioneController {
    @Autowired
    private TransazioneService transazioneService;

    @PostMapping("/{metodoId}")
    public TransazioniDTO creaTransazione(
            @PathVariable long metodoId,
            @RequestParam String descrizione,
            @RequestParam BigDecimal importo) {
        return transazioneService.registraTransazione(metodoId, descrizione, importo);
    }
}

