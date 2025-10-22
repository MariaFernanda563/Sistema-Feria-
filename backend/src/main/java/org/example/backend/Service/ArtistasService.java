package org.example.backend.Service;

import org.example.backend.Models.Artistas;
import org.example.backend.Repository.ArtistasRepo;
import org.springframework.stereotype.Service;

@Service
public class ArtistasService {
    private final ArtistasRepo repository;

    public ArtistasService(ArtistasRepo repository) {
        this.repository = repository;
    }

    public Artistas crearArtistas(Artistas artistas){
        return repository.save(artistas);
    }
}
