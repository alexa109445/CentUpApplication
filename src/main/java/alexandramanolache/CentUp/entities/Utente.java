package alexandramanolache.CentUp.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "utenti")
@Data
@NoArgsConstructor
public class Utente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String cognome;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "numero_di_telefono", unique = true)
    private String numeroDiTelefono;

    @Column(nullable = false)
    private String password;

    @Column(name = "saldo_salvadanaio")
    private BigDecimal saldoSalvadanaio = BigDecimal.ZERO;

    @Column(name = "obiettivo_valore")
    private Double obiettivoValore = 100.0;

    @Column(name = "obiettivo_nome")
    private String obiettivoNome = "Risparmio Generico";

    @Column(name = "obiettivo_icona")
    private String obiettivoIcona = "bi-piggy-bank-fill";

    @OneToMany(mappedBy = "utente", cascade = CascadeType.ALL)
    private List<Obiettivo> obbiettivi;

    @OneToMany(mappedBy = "utente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Donazione> donazioni;


}