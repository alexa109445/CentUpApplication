package alexandramanolache.CentUp.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "enti_beneficenza")
public class EnteBeneficenza {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(columnDefinition = "TEXT")
    private String descrizione;

    private String logoUrl;

}

