package com.pagam.repository;

import com.pagam.entity.Mesure;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MesureRepository extends JpaRepository<Mesure, Long> {
    List<Mesure> findTop10ByCapteurIdOrderByTimestampDesc(Long capteurId);
}
