package fr.eni.gestionavis.bll;

import fr.eni.gestionavis.bo.Avis;
import fr.eni.gestionavis.bo.vin.Bouteille;
import fr.eni.gestionavis.dal.AvisRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class AvisServiceImpl implements AvisService {

    private AvisRepository avisRepository;
    @Override
    public List<Avis> findByBouteille(Bouteille bouteille) {
        final Optional<Bouteille> optionalBouteille =
    }
}
