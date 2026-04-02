package fr.eni.gestionavis.bll;

import fr.eni.gestionavis.bo.Avis;
import fr.eni.gestionavis.bo.vin.Bouteille;

import java.util.List;

public interface AvisService {

    List<Avis> findByBouteille(Bouteille bouteille);
}
