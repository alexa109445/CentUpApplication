package alexandramanolache.CentUp.services;

import alexandramanolache.CentUp.dto.EnteBeneficenzaDTO;
import alexandramanolache.CentUp.entities.EnteBeneficenza;
import alexandramanolache.CentUp.repository.EnteBeneficenzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EnteBeneficenzaService {
    @Autowired
    private EnteBeneficenzaRepository enteBeneficenzaRepository;

    public List<EnteBeneficenzaDTO> getAllEnti() {
        //prendo gli enti dal DB
        List<EnteBeneficenza> entiDalDb = enteBeneficenzaRepository.findAll();

        //preparo la lista dei DTO
        List<EnteBeneficenzaDTO> listaRisultati = new ArrayList<>();

        for (int i = 0; i < entiDalDb.size(); i++) {
            EnteBeneficenza enteCorrente = entiDalDb.get(i);
            EnteBeneficenzaDTO scatolaDati = new EnteBeneficenzaDTO();

            scatolaDati.setId(enteCorrente.getId());
            scatolaDati.setNome(enteCorrente.getNome());
            scatolaDati.setDescrizione(enteCorrente.getDescrizione());
            scatolaDati.setLogoUrl(enteCorrente.getLogoUrl());

            listaRisultati.add(scatolaDati);
        }

        return listaRisultati;
    }
}
