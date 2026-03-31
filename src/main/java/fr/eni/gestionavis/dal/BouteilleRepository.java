package fr.eni.gestionavis.dal;

import fr.eni.gestionavis.bo.vin.Bouteille;
import fr.eni.gestionavis.bo.vin.clecomposite.BouteilleId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BouteilleRepository extends MongoRepository<Bouteille, BouteilleId> {
    BouteilleId id(BouteilleId id);
    Bouteille findByIdIdBouteille(int idBouteille);
}
