package alexandramanolache.CentUp.dto;

import lombok.Data;

@Data
public class MetodoPagamentoDTO {
    private String circuito;
    private String ultimeQuattroCifre;
    private String scadenzaMeseAnno;
    private String tokenCollegamento;
}
