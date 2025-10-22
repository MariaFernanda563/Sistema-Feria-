package org.example.backend.Controllers;

import org.example.backend.Models.Boleteria;
import org.example.backend.Service.BoleteriaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/boleteria")
@CrossOrigin(origins = "*")
public class BoleteriaControllers {
    private final BoleteriaService service;

    public BoleteriaControllers(BoleteriaService service) {
        this.service = service;
    }

    @PostMapping("/crear")
    public ResponseEntity<Boleteria> crear(Boleteria boleteria){
        Boleteria nuevaBoleteria = service.crear(boleteria);
        return ResponseEntity.ok(nuevaBoleteria);
    }
}
