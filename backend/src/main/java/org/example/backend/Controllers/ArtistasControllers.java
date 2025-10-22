package org.example.backend.Controllers;

import org.example.backend.Models.Artistas;
import org.example.backend.Service.ArtistasService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/artistas")
@CrossOrigin(origins = "*")
public class ArtistasControllers {
    public final ArtistasService service;

    public ArtistasControllers(ArtistasService service) {
        this.service = service;
    }

    public ResponseEntity<Artistas> crear(Artistas artistas){
        Artistas nuevoArtista = service.crearArtistas(artistas);
        return ResponseEntity.ok(nuevoArtista);
    }

}
