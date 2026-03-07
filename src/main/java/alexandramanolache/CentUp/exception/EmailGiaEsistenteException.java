package alexandramanolache.CentUp.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class EmailGiaEsistenteException extends RuntimeException {
    public EmailGiaEsistenteException(String messaggio) {
        super(messaggio);
    }
}

