package com.pagam.controller;

import com.pagam.service.CapteurService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/capteurs")
@RequiredArgsConstructor
public class CapteurController {

    private final CapteurService capteurService;

    @GetMapping
    public String dashboardCapteurs(Model model) {
        // Pré-remplir la liste des capteurs côté serveur
        model.addAttribute("capteurs", capteurService.tousLesCapteurs());
        return "capteurs/capteur"; // Thymeleaf rendra /templates/capteurs.html
    }
}
