package fr.eni.gestionavis.bo;

import fr.eni.gestionavis.dal.AvisRepository;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@TestMethodOrder(MethodOrderer.MethodName.class)
@SpringBootTest
public class TestAvis {

    @Autowired
    private AvisRepository avisRepository;

    @Test
    void test01_sauverUnAvis() {

        Avis avis = Avis.builder()
                .note(4)
                .commentaire("Un vin d'une grande qualité")
                .date(LocalDateTime.of(2023, 07, 24, 10, 45))
                .build();

        Avis avisDB = avisRepository.save(avis);

        log.info(avisDB.toString());

        Assertions.assertThat(avis.getId()).isNotBlank();
    }

    @Test
    void test01_remonterTousLesAvis() {

        Avis avis1 = Avis.builder()
                .note(4)
                .commentaire("Un vin d'une grande qualité")
                .date(LocalDateTime.of(2023, 07, 24, 10, 45))
                .build();

        Avis avis2 = Avis.builder()
                .note(5)
                .commentaire("Un vin exceptionnel")
                .date(LocalDateTime.of(202, 9, 8, 10, 45))
                .build();

        avisRepository.save(avis1);
        avisRepository.save(avis2);

        List<Avis> listAvis = avisRepository.findAll();

        log.info(listAvis.toString());

        Assertions.assertThat(listAvis.size()).isGreaterThan(0);
    }
}
