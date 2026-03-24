package alexandramanolache.CentUp.dto;

import lombok.Data;

@Data
public class RegistrazioneDTO {
    private String email;
    private String password;
    private String nome;
    private String cognome;
    private String numeroDiTelefono;
}
