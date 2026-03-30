package fr.eni.gestionavis.association;

import fr.eni.gestionavis.bo.Avis;
import fr.eni.gestionavis.bo.Client;
import fr.eni.gestionavis.dal.AvisRepository;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@Slf4j
@SpringBootTest
@TestMethodOrder(MethodOrderer.MethodName.class)
public class TestAssoComposition {

    @Autowired
    private AvisRepository avisRepository;

    @Test
    void test01_save() {

        Avis avis = Avis.builder()
                .note(4)
                .commentaire("Doux, à déguster frais")
                .date(LocalDateTime.of(2023, 07, 24, 10, 45))
                .build();

        Client client = Client.builder()
                .pseudo("bobeponge@email.fr")
                .quantiteCommandee(11)
                .build();

        avis.setClient(client);

        Avis avisDB = avisRepository.save(avis);

        log.info(avisDB.toString());

        Assertions.assertThat(avisDB.getId()).isNotBlank();
    }
}
