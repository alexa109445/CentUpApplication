package alexandramanolache.CentUp.controller;

import alexandramanolache.CentUp.dto.ObiettivoDTO;
import alexandramanolache.CentUp.services.ObiettivoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/obiettivi")
@CrossOrigin(origins = {"http://localhost:5137"})
public class ObiettivoController {
    @Autowired
    private ObiettivoService obiettivoService;

    //endpoint per creare un nuovo obbiettivo
    @PostMapping("/{utenteId}")
    public ObiettivoDTO creaObiettivo(
            @PathVariable Long utenteId,
            @RequestParam String nome,
            @RequestParam BigDecimal importoTarget) {

        return obiettivoService.creaObiettivo(utenteId, nome, importoTarget);
    }

    //leggo gli obiettivi e controllo se sono stati aggiunti
    @GetMapping("/{utenteId}")
    public List<ObiettivoDTO> getObiettiviUtente(@PathVariable Long utenteId) {
        return obiettivoService.getObiettiviUtente(utenteId);
    }
}

