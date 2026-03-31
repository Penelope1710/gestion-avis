package fr.eni.gestionavis.association;

import fr.eni.gestionavis.bo.Avis;
import fr.eni.gestionavis.bo.Client;
import fr.eni.gestionavis.bo.vin.Bouteille;
import fr.eni.gestionavis.dal.AvisRepository;
import fr.eni.gestionavis.dal.BouteilleRepository;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
@Slf4j
@TestMethodOrder(MethodOrderer.MethodName.class)

public class TestAssoDBRef {

    @Autowired
    private AvisRepository avisRepository;
    @Autowired
    private BouteilleRepository bouteilleRepository;

    @Test
    void test01_saveAvisClientBouteill() {

        //le mieux est d'aller récupérer les bouteilles en BDD
        final List<Bouteille> listeBouteilleDB = bouteilleRepository.findAll();
        Assertions.assertThat(listeBouteilleDB).isNotNull();
        Assertions.assertThat(listeBouteilleDB).isEmpty();

        final  Bouteille bouteilleDB = listeBouteilleDB.get(0);

        final Avis avis = Avis.builder()
                .note(4)
                .commentaire("Doux, à déguster frais")
                .date(LocalDateTime.of(2023, 07, 24, 10, 45))
                .build();

        final Client client = Client.builder()
                .pseudo("bobeponge@email.fr")
                .quantiteCommandee(11)
                .build();

        avis.setBouteille(bouteilleDB);

       final Avis avisDB = avisRepository.save(avis);

        log.info(avisDB.toString());

        Assertions.assertThat(avisDB.getId()).isNotBlank();
    }
}
