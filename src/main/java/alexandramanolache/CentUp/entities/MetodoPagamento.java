package alexandramanolache.CentUp.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "metodi_pagamento")
@Data
public class MetodoPagamento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String circuito;

    @Column(name = "ultime_quattro_cifre")
    private String ultimeQuattroCifre;

    @Column(name = "scadenza_mese_anno")
    private String scadenzaMeseAnno;

    @Column(name = "token_collegamento")
    private String tokenCollegamento;

    @ManyToOne
    @JoinColumn(name = "utente_id, nullable= false")
    private Utente utente;

    private BigDecimal saldo = BigDecimal.ZERO;


}
