package alexandramanolache.CentUp.controller;

import alexandramanolache.CentUp.services.DonazioneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/donazioni")
@CrossOrigin(origins = {"http://localhost:5137"})
public class DonazioneController {
    @Autowired
    private DonazioneService donazioneService;

    @PostMapping("/svuota/{utenteId}/{enteId}")
    public String dona(@PathVariable Long utenteId, @PathVariable Long enteId) {
        return donazioneService.svuotaSalvadanaio(utenteId, enteId);
    }
}
