package com.pagam.service;

import com.pagam.entity.Capteur;
import com.pagam.entity.Mesure;
import com.pagam.repository.CapteurRepository;
import com.pagam.repository.MesureRepository;
import com.pagam.service.WebSocketAlerteService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class CapteurService {

    private final WebSocketAlerteService wsAlerteService;
    private final CapteurRepository capteurRepository;
    private final MesureRepository mesureRepository;

    @Scheduled(fixedRate = 15 * 60 * 1000)
    public void simulerMesures() {
        List<Capteur> capteurs = capteurRepository.findAll();
        for (Capteur c : capteurs) {
            double temperature = 25 + Math.random() * 10;
            double humidite = 60 + Math.random() * 20;
            double luminosite = 400 + Math.random() * 100;

            String niveauAlerte;
            String message;
            if(temperature > 30) { niveauAlerte = "🔴"; message = "Température élevée"; }
            else { niveauAlerte = "🟢"; message = "Tout va bien"; }

            Map<String, Object> payload = Map.of(
                    "id", c.getId(),
                    "alerte", niveauAlerte,
                    "temperature", temperature,
                    "humidite", humidite,
                    "luminosite", luminosite,
                    "message", message,
                    "localisation", c.getLocalisation()
            );

            // Envoyer au front
            wsAlerteService.envoyerAlerte(payload);
        }
    }

    public List<Capteur> tousLesCapteurs() {
        return capteurRepository.findAll();

    }

    public List<Mesure> getDernieresMesures(Long capteurId) {
        // Récupère les 10 dernières mesures du capteur triées par horodatage décroissant
        return mesureRepository.findTop10ByCapteurIdOrderByHorodatageDesc(capteurId);
    }

    public boolean estAlerte(double valeur, String type) {
        return switch (type) {
            case "SOL" -> valeur < 40;                      // trop sec
            case "HUMIDITE" -> valeur < 45 || valeur > 75; // trop sec ou trop humide
            case "TEMP" -> valeur > 30;                     // trop chaud
            default -> false;                               // pas d'alerte pour les autres types
        };
    }
}
