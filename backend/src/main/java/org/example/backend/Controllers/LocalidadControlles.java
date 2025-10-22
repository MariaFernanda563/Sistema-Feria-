package org.example.backend.Controllers;

import org.example.backend.Models.Localidades;
import org.example.backend.Service.LocalidadService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/localidades")
@CrossOrigin(origins = "*")
public class LocalidadControlles {
    public final LocalidadService service;

    public LocalidadControlles(LocalidadService service) {
        this.service = service;
    }

    @PostMapping("/crear")
    public ResponseEntity<Localidades> crear(Localidades localidades){
        Localidades nuevaLocalidad = service.crearLocalidades(localidades);
        return ResponseEntity.ok(nuevaLocalidad);
    }


}
