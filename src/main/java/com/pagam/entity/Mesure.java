package com.pagam.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Mesure {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Capteur capteur;

    private double temperature;
    private double humidite;
    private double luminosite;

    private String horodatage;  // stocke date/heure
    private int besoinEau;

    // Avant que la mesure ne soit persistée, remplir horodatage si vide
    @PrePersist
    public void prePersist() {
        if (horodatage == null || horodatage.isEmpty()) {
            horodatage = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
        }
    }

    public String getTimestamp() {
        return horodatage;
    }
}
