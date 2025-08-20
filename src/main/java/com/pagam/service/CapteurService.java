package com.pagam.service;

import com.pagam.entity.Capteur;
import com.pagam.entity.Mesure;
import com.pagam.repository.CapteurRepository;
import com.pagam.repository.MesureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class CapteurService {

    private final CapteurRepository capteurRepo;
    private final MesureRepository mesureRepo;
    private final Random random = new Random();
    private final NotificationService notificationService;
    private final AlerteService alerteService;


    public Capteur ajouterCapteur(Capteur capteur) {
        return capteurRepo.save(capteur);
    }

    public List<Capteur> tousLesCapteurs() {
        return capteurRepo.findAll();
    }

    public List<Mesure> getDernieresMesures(Long capteurId) {
        return mesureRepo.findTop10ByCapteurIdOrderByTimestampDesc(capteurId);
    }


    // Simulation de mesures toutes les 15 minutes
    @Scheduled(fixedRate = 15 * 60 * 1000)
    public void simulerMesures() {
        List<Capteur> capteurs = capteurRepo.findAll();
        for (Capteur c : capteurs) {
            double valeur = genererValeur(c.getType());
            Mesure m = Mesure.builder()
                    .capteur(c)
                    .valeur(valeur)
                    .timestamp(LocalDateTime.now())
                    .build();
            mesureRepo.save(m);

            if (alerte(valeur, c.getType())) {
                String alertMsg = "⚠️ Alerte capteur " + c.getReference() +
                        " (" + c.getType() + ") valeur: " + valeur;
                System.out.println(alertMsg);
                notificationService.envoyerAlerte(alertMsg);
            }
            String alertMsg = "⚠️ Capteur " + c.getReference() + " (" + c.getType() + ") valeur: " + valeur;
            notificationService.envoyerAlerte(alertMsg);

            EmailService emailService = null;
            emailService.envoyerAlerteEmail(
                    "destinataire@example.com", "Alerte Capteur " + c.getReference(), alertMsg
            );

// ➕ Enregistrer dans base
            alerteService.enregistrer(alertMsg, c.getType(), c.getReference(), c.getLocalisation(), valeur);


        }
    }

    private double genererValeur(String type) {
        return switch (type) {
            case "SOL" -> 30 + random.nextDouble() * 40;  // Exemple 30-70%
            case "HUMIDITE" -> 40 + random.nextDouble() * 40; // 40-80%
            case "TEMP" -> 15 + random.nextDouble() * 20; // 15-35°C
            default -> 0;
        };
    }

    private boolean alerte(double valeur, String type) {
        return switch (type) {
            case "SOL" -> valeur < 40;  // trop sec
            case "HUMIDITE" -> valeur < 45 || valeur > 75;
            case "TEMP" -> valeur > 30;
            default -> false;
        };
    }
    public boolean estAlerte(double valeur, String type) {
        return switch (type) {
            case "SOL" -> valeur < 40;
            case "HUMIDITE" -> valeur < 45 || valeur > 75;
            case "TEMP" -> valeur > 30;
            default -> false;
        };
    }
    
}
