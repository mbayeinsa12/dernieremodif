package com.pagam.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pagam.entity.CapteurData;
import com.pagam.service.CapteurDataService;

@RestController
@RequestMapping("/api/capteur-data")
public class CapteurDataController {

    @Autowired
    private CapteurDataService capteurDataService;

    @GetMapping
    public List<CapteurData> getAllCapteurData() {
        return capteurDataService.getAllCapteurData();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CapteurData> getCapteurDataById(@PathVariable Long id) {
        Optional<CapteurData> capteurData = capteurDataService.getCapteurDataById(id);
        return capteurData.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public CapteurData createCapteurData(@RequestBody CapteurData capteurData) {
        return capteurDataService.saveCapteurData(capteurData);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCapteurData(@PathVariable Long id) {
        capteurDataService.deleteCapteurData(id);
        return ResponseEntity.noContent().build();
    }
}
