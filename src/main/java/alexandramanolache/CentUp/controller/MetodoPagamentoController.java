package alexandramanolache.CentUp.controller;

import alexandramanolache.CentUp.dto.MetodoPagamentoDTO;
import alexandramanolache.CentUp.entities.MetodoPagamento;
import alexandramanolache.CentUp.services.MetodoPagamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5174")
@RestController
@RequestMapping("/api/metodi-pagamento")
public class MetodoPagamentoController {

    @Autowired
    private MetodoPagamentoService metodoPagamentoService;

    @PostMapping("/{utenteId}")
    public ResponseEntity<MetodoPagamento> aggiugiMetodo(
            @PathVariable Long utenteId,
            @RequestBody MetodoPagamentoDTO metodoDTO) {
        MetodoPagamento nuovoMetodo = metodoPagamentoService.salvaMetodoDaDTO(utenteId, metodoDTO);
        return new ResponseEntity<>(nuovoMetodo, HttpStatus.CREATED);
    }

    @GetMapping("/{utenteId}")
    public List<MetodoPagamento> getMetodiPagamento(@PathVariable Long utenteId) {
        return metodoPagamentoService.getMetodiByUtente(utenteId);
    }
}

