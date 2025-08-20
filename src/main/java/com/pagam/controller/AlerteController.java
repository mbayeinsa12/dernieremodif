package com.pagam.controller;

import com.pagam.entity.Alerte;
import com.pagam.service.AlerteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alertes")
@RequiredArgsConstructor
public class AlerteController {

    private final AlerteService alerteService;

    @GetMapping
    public List<Alerte> toutes() {
        return alerteService.getToutes();
    }

    @GetMapping("/type/{type}")
    public List<Alerte> parType(@PathVariable String type) {
        return alerteService.getParType(type);
    }
}
