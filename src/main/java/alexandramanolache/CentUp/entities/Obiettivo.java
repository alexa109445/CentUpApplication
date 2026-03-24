package alexandramanolache.CentUp.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Data
@Table(name = "obbiettivi")
public class Obiettivo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, name = "importo_target")
    private BigDecimal importoTarget;

    @Column(nullable = false)
    private boolean raggiunto = false;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "utente_id", nullable = false)
    private Utente utente;

}
