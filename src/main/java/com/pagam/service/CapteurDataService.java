package com.pagam.service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pagam.entity.CapteurData;
import com.pagam.repository.CapteurDataRepository;

@Service
public class CapteurDataService {

    /**
     * Statistiques météo sur une période : min, max, moyenne pour température,
     * humidité, pression.
     */
    public MeteoStats getMeteoStats(java.time.LocalDateTime from, java.time.LocalDateTime to) {
        List<CapteurData> data = capteurDataRepository.findAll().stream()
                .filter(cd -> cd.getDateMesure() != null && !cd.getDateMesure().isBefore(from) && !cd.getDateMesure().isAfter(to))
                .toList();
        if (data.isEmpty()) {
            return new MeteoStats();
        }

        double tempMin = data.stream().filter(cd -> cd.getTemperature() != null).mapToDouble(CapteurData::getTemperature).min().orElse(Double.NaN);
        double tempMax = data.stream().filter(cd -> cd.getTemperature() != null).mapToDouble(CapteurData::getTemperature).max().orElse(Double.NaN);
        double tempAvg = data.stream().filter(cd -> cd.getTemperature() != null).mapToDouble(CapteurData::getTemperature).average().orElse(Double.NaN);

        double humMin = data.stream().filter(cd -> cd.getHumidite() != null).mapToDouble(CapteurData::getHumidite).min().orElse(Double.NaN);
        double humMax = data.stream().filter(cd -> cd.getHumidite() != null).mapToDouble(CapteurData::getHumidite).max().orElse(Double.NaN);
        double humAvg = data.stream().filter(cd -> cd.getHumidite() != null).mapToDouble(CapteurData::getHumidite).average().orElse(Double.NaN);

        double presMin = data.stream().filter(cd -> cd.getPression() != null).mapToDouble(CapteurData::getPression).min().orElse(Double.NaN);
        double presMax = data.stream().filter(cd -> cd.getPression() != null).mapToDouble(CapteurData::getPression).max().orElse(Double.NaN);
        double presAvg = data.stream().filter(cd -> cd.getPression() != null).mapToDouble(CapteurData::getPression).average().orElse(Double.NaN);

        return new MeteoStats(tempMin, tempMax, tempAvg, humMin, humMax, humAvg, presMin, presMax, presAvg);
    }

    public static class MeteoStats {

        public double temperatureMin;
        public double temperatureMax;
        public double temperatureMoyenne;
        public double humiditeMin;
        public double humiditeMax;
        public double humiditeMoyenne;
        public double pressionMin;
        public double pressionMax;
        public double pressionMoyenne;

        public MeteoStats() {
        }

        public MeteoStats(double tmin, double tmax, double tavg, double hmin, double hmax, double havg, double pmin, double pmax, double pavg) {
            this.temperatureMin = tmin;
            this.temperatureMax = tmax;
            this.temperatureMoyenne = tavg;
            this.humiditeMin = hmin;
            this.humiditeMax = hmax;
            this.humiditeMoyenne = havg;
            this.pressionMin = pmin;
            this.pressionMax = pmax;
            this.pressionMoyenne = pavg;
        }
    }

    @Autowired
    private CapteurDataRepository capteurDataRepository;

    public List<CapteurData> getAllCapteurData() {
        return capteurDataRepository.findAll();
    }

    public Optional<CapteurData> getCapteurDataById(Long id) {
        return capteurDataRepository.findById(id);
    }

    public CapteurData saveCapteurData(CapteurData capteurData) {
        // Récupérer la dernière mesure enregistrée (par dateMesure la plus récente)
        /**
         * Enregistre une nouvelle donnée capteur après validation métier.
         * Refuse si la différence de température avec la dernière mesure
         * dépasse 10°C. Refuse si la date de mesure est absente.
         *
         * @param capteurData la donnée à enregistrer
         * @return la donnée enregistrée
         */
        if (capteurData.getDateMesure() == null) {
            throw new IllegalArgumentException("La date de mesure est obligatoire.");
        }
        // Récupérer la dernière mesure enregistrée (par dateMesure la plus récente)
        Optional<CapteurData> lastOpt = capteurDataRepository.findAll().stream()
                .filter(cd -> cd.getDateMesure() != null)
                .max(Comparator.comparing(cd -> cd.getDateMesure()));
        if (lastOpt.isPresent() && capteurData.isTemperatureDifferenceTooHigh(lastOpt.get())) {
            throw new IllegalArgumentException("La différence de température avec la dernière mesure dépasse 10 degrés.");
        }
        return capteurDataRepository.save(capteurData);
    }

    public void deleteCapteurData(Long id) {
        capteurDataRepository.deleteById(id);
    }
}
