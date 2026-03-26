package alexandramanolache.CentUp.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "transazioni")
public class Transazione {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descrizione;
    private BigDecimal importo;
    private BigDecimal arrotondamento;
    private LocalDateTime dataTransazione;

    @ManyToOne
    @JoinColumn(name = "metodo_pagamento_id")
    @JsonIgnoreProperties({"utente", "transazioni"})
    private MetodoPagamento metodoPagamento;
}