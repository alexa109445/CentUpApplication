package alexandramanolache.CentUp.controller;

import alexandramanolache.CentUp.entities.Carta;
import alexandramanolache.CentUp.repository.CartaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RestController
public class CartaController {
    private final CartaRepository cartaRepository;

    public CartaController(CartaRepository cartaRepository) {
        this.cartaRepository = cartaRepository;
    }

    @PostMapping
    public Carta aggiungiCarta(@RequestBody Carta nuovaCarta) {
        return cartaRepository.save(nuovaCarta);
    }

    @GetMapping("/utente/{utenteId}")
    public List<Carta> getCarteUtente(@PathVariable Long utenteId) {
        return cartaRepository.findByUtenteId(utenteId);
    }
}

