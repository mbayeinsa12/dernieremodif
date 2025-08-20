package com.pagam.controller;

import com.pagam.entity.Capteur;
import com.pagam.entity.Mesure;
import com.pagam.service.CapteurService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/capteurs")
@RequiredArgsConstructor
public class CapteurController {

    private final CapteurService service;

    @PostMapping("/ajouter")
    public Capteur ajouter(@RequestBody Capteur capteur) {
        return service.ajouterCapteur(capteur);
    }

    @GetMapping
    public List<Capteur> lister() {
        return service.tousLesCapteurs();
    }

    @GetMapping("/{id}/mesures")
    public List<Mesure> mesures(@PathVariable Long id) {
        return service.getDernieresMesures(id);
    }
}
