package fr.eni.gestionavis.clecomposite;

import fr.eni.gestionavis.bo.vin.Bouteille;
import fr.eni.gestionavis.bo.vin.clecomposite.BouteilleId;
import fr.eni.gestionavis.dal.BouteilleRepository;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;

@Slf4j
@SpringBootTest
@TestMethodOrder(MethodOrderer.MethodName.class)
public class TestCleComposite {

    @Autowired
    private BouteilleRepository bouteilleRepository;

    @Test
    void Test01_insertBouteille() {

        BouteilleId bouteilleId = BouteilleId.builder()
                .idBouteille(2298)
                .idRegion(5)
                .idCouleur(1)
                .build();

        Bouteille bouteille = Bouteille.builder()
                .bouteilleId(bouteilleId)
                .nom("Vin blanc Eni")
                .build();

        Bouteille bouteilleDB = bouteilleRepository.save(bouteille);

        log.info(bouteilleDB.toString());

        Assertions.assertThat(bouteilleDB).isEqualTo(bouteille);
    }

    @Test
    void test02_findOneById() {

        BouteilleId bouteilleId = BouteilleId.builder()
                .idBouteille(2298)
                .idRegion(5)
                .idCouleur(1)
                .build();

        Optional<Bouteille> listeBouteille = bouteilleRepository.findById(bouteilleId);

        log.info(listeBouteille.toString());

        Assertions.assertThat(listeBouteille).isPresent();
    }
}
