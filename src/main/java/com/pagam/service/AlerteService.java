package com.pagam.service;

import com.pagam.entity.Alerte;
import com.pagam.repository.AlerteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AlerteService {

    private final AlerteRepository repo;


    public void enregistrer(String message, String type, String reference, String localisation, double valeur) {
        Alerte a = Alerte.builder()
                .message(message)
                .type(type)
                .capteurReference(reference)
                .localisation(localisation)
                .valeur(valeur)
                .timestamp(LocalDateTime.now())
                .build();
        repo.save(a);
    }

    public List<Alerte> getToutes() {
        return repo.findAll();
    }

    public List<Alerte> getParType(String type) {
        return repo.findByTypeOrderByTimestampDesc(type);
    }
}
