package com.pagam.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.pagam.entity.Utilisateur;
import com.pagam.repository.UtilisateurRepository;

@Controller
@RequestMapping("/utilisateurs")
public class UtilisateurController {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public UtilisateurController(UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Liste des utilisateurs
    @GetMapping
    public String listeUtilisateurs(Model model) {
        List<Utilisateur> utilisateurs = utilisateurRepository.findAll();
        model.addAttribute("utilisateurs", utilisateurs);
        return "utilisateurs/utilisateur"; // fichier template
    }

    // Formulaire création utilisateur
    @GetMapping("/creer")
    public String creerUtilisateurForm(Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        return "utilisateurs/creer-utilisateur";
    }

    @PostMapping("/creer")
    public String creerUtilisateur(@ModelAttribute Utilisateur utilisateur) {
        // Encoder le mot de passe si non vide
        if (utilisateur.getMotDePasse() != null && !utilisateur.getMotDePasse().isEmpty()) {
            utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
        }
        utilisateurRepository.save(utilisateur);
        return "redirect:/utilisateurs";
    }

    // Formulaire modification utilisateur
    @GetMapping("/modifier/{id}")
    public String modifierUtilisateurForm(@PathVariable Long id, Model model) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé : " + id));
        model.addAttribute("utilisateur", utilisateur);
        return "utilisateurs/modifier-utilisateur";
    }

    @PostMapping("/modifier/{id}")
    public String modifierUtilisateur(@PathVariable Long id,
            @ModelAttribute Utilisateur utilisateur) {
        utilisateur.setId(id);
        // Encoder le mot de passe si non vide et non déjà encodé
        if (utilisateur.getMotDePasse() != null && !utilisateur.getMotDePasse().isEmpty()
                && !utilisateur.getMotDePasse().startsWith("$2a$")) {
            utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
        }
        utilisateurRepository.save(utilisateur);
        return "redirect:/utilisateurs";
    }

    // Supprimer utilisateur
    @GetMapping("/supprimer/{id}")
    public String supprimerUtilisateur(@PathVariable Long id) {
        utilisateurRepository.deleteById(id);
        return "redirect:/utilisateurs";
    }

    // Détail utilisateur
    @GetMapping("/detail/{id}")
    public String detailUtilisateur(@PathVariable Long id, Model model) {
        Optional<Utilisateur> opt = utilisateurRepository.findById(id);
        if (opt.isEmpty()) {
            return "redirect:/utilisateurs";
        }
        model.addAttribute("utilisateur", opt.get());
        return "utilisateurs/detail-utilisateur";
    }
}
