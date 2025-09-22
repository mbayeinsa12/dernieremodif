package com.pagam.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pagam.entity.CapteurData;

@Repository
public interface CapteurDataRepository extends JpaRepository<CapteurData, Long> {

    // Ajoutez ici des méthodes personnalisées si besoin
    List<CapteurData> findByTemperatureGreaterThan(Double temperature);

    List<CapteurData> findByHumiditeGreaterThan(Double humidite);

    List<CapteurData> findByLuminositeGreaterThan(Double luminosite);
}
