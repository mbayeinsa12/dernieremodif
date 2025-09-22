package com.pagam.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CapteurData implements Serializable {

    /**
     * Vérifie si la différence de température entre deux mesures dépasse 10
     * degrés.
     *
     * @param other autre CapteurData à comparer
     * @return true si la différence est supérieure à 10, false sinon
     */
    public boolean isTemperatureDifferenceTooHigh(CapteurData other) {
        if (this.temperature == null || other == null || other.temperature == null) {
            return false;
        }
        return Math.abs(this.temperature - other.temperature) > 10;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double temperature;
    private Double humidite;
    private Double luminosite;
    private Double pression;
    private Double vitesseVent;
    private String directionVent;
    private Double precipitations;

    private java.time.LocalDateTime dateMesure;

    // Constructeurs
    public CapteurData() {
    }

    public CapteurData(Double temperature, Double humidite, Double luminosite, Double pression, Double vitesseVent, String directionVent, Double precipitations, java.time.LocalDateTime dateMesure) {
        this.temperature = temperature;
        this.humidite = humidite;
        this.luminosite = luminosite;
        this.pression = pression;
        this.vitesseVent = vitesseVent;
        this.directionVent = directionVent;
        this.precipitations = precipitations;
        this.dateMesure = dateMesure;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getHumidite() {
        return humidite;
    }

    public void setHumidite(Double humidite) {
        this.humidite = humidite;
    }

    public Double getLuminosite() {
        return luminosite;
    }

    public void setLuminosite(Double luminosite) {
        this.luminosite = luminosite;
    }

    public Double getPression() {
        return pression;
    }

    public void setPression(Double pression) {
        this.pression = pression;
    }

    public Double getVitesseVent() {
        return vitesseVent;
    }

    public void setVitesseVent(Double vitesseVent) {
        this.vitesseVent = vitesseVent;
    }

    public String getDirectionVent() {
        return directionVent;
    }

    public void setDirectionVent(String directionVent) {
        this.directionVent = directionVent;
    }

    public Double getPrecipitations() {
        return precipitations;
    }

    public void setPrecipitations(Double precipitations) {
        this.precipitations = precipitations;
    }

    public java.time.LocalDateTime getDateMesure() {
        return dateMesure;
    }

    public void setDateMesure(java.time.LocalDateTime dateMesure) {
        this.dateMesure = dateMesure;
    }
}
