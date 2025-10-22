package org.example.backend.Controllers;

import org.example.backend.Models.Eventos;
import org.example.backend.Service.EventosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/services")
@CrossOrigin(origins = "*")
public class ServiceControllers {
    public final EventosService service;

    public ServiceControllers(EventosService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<Eventos> crear(@RequestBody Eventos evento){
        Eventos nuevoEvento = service.crear(evento);
        return ResponseEntity.ok(nuevoEvento);
    }
}
