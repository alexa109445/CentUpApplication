package alexandramanolache.CentUp.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class UtenteDTO {
    private Long id;
    private String nome;
    private String cognome;
    private String email;
    private String numeroDiTelefono;
    private BigDecimal saldoSalvadanaio;
    private Double obiettivoValore;
    private String obiettivoNome;
    private String obiettivoIcona;
}

