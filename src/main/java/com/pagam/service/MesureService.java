package com.pagam.service;

import com.pagam.entity.Capteur;
import com.pagam.entity.Mesure;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MesureService {

    private final WebSocketService webSocketService;

    public void enregistrerMesure(Capteur capteur, Mesure mesure) {
        // calcul alerte selon conditions
        String alerte = "🟢";
        if(mesure.getTemperature() > 30) alerte = "🟡";
        if(mesure.getTemperature() > 40) alerte = "🔴";

        String messageML = "Mesure reçue"; // peut venir d'un traitement ML

        // envoyer via WebSocket
        webSocketService.envoyerMesure(capteur, mesure, alerte, messageML);

        // persister la mesure en base si besoin
        // mesureRepository.save(mesure);
    }
}
