package alexandramanolache.CentUp.controller;

import alexandramanolache.CentUp.dto.EnteBeneficenzaDTO;
import alexandramanolache.CentUp.services.EnteBeneficenzaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/enti")
@CrossOrigin(origins = {"http://localhost:5137", "http://localhost:5173", "http://localhost:5174"})
public class EnteBeneficenzaController {

    @Autowired
    private EnteBeneficenzaService enteBeneficenzaService;

    @GetMapping
    public List<EnteBeneficenzaDTO> getEnti() {
        return enteBeneficenzaService.getAllEnti();
    }
}