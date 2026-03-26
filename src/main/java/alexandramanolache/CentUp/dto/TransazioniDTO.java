package alexandramanolache.CentUp.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TransazioniDTO {
    private Long id;
    private String descrizione;
    private BigDecimal importo;
    private BigDecimal arrotondamento;
    private LocalDateTime dataTransazione;
    private java.math.BigDecimal nuovoSaldoUtente;

}
