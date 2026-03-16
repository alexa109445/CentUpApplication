package alexandramanolache.CentUp.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ObiettivoDTO {
    private Long id;
    private String nome;
    private BigDecimal importoTarget;
    private boolean raggiunto;
}
