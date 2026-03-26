package alexandramanolache.CentUp.controller;

import alexandramanolache.CentUp.entities.Carta;
import alexandramanolache.CentUp.repository.CartaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin
@RequestMapping("/api/carte")
@RestController
public class CartaController {
    private final CartaRepository cartaRepository;

    public CartaController(CartaRepository cartaRepository) {
        this.cartaRepository = cartaRepository;
    }

    @DeleteMapping("/{id}")
    public void eliminaCarta(@PathVariable Long id) {
        cartaRepository.deleteById(id);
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

