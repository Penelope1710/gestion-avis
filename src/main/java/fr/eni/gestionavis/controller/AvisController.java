package fr.eni.gestionavis.controller;

import fr.eni.gestionavis.bll.AvisService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/bouteilles")
public class AvisController {

    private AvisService bouteilleService;

    @GetMapping
    public ResponseEntity<?>

}
