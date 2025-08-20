package com.pagam.service;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class SimulationService {

    private final SimpMessagingTemplate messagingTemplate;
    private final Random random = new Random();

    public SimulationService(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    // Simulation toutes les 10 secondes
    @Scheduled(fixedRate = 10000)
    public void simulerDonnees() {
        double temperature = 15 + random.nextDouble() * 20;
        double humidite = 30 + random.nextDouble() * 50;
        double luminosite = random.nextDouble() * 1000;

        String message = String.format("[%s] Temp: %.1f°C, Hum: %.1f%%, Lum: %.1f lux",
                LocalDateTime.now(), temperature, humidite, luminosite);

        // Envoi au topic /topic/alertes
        messagingTemplate.convertAndSend("/topic/alertes", message);
        System.out.println("📡 Mesure envoyée : " + message);
    }
}
