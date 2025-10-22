package org.example.backend.Service;

import org.example.backend.Models.Localidades;
import org.example.backend.Repository.LocalidadesRepo;
import org.springframework.stereotype.Service;

@Service
public class LocalidadService {
    private final LocalidadesRepo repo;

    public LocalidadService(LocalidadesRepo repo) {
        this.repo = repo;
    }

    //Service para crear
    public Localidades crearLocalidades(Localidades localidades){
        Localidades nuevaLocalidad = repo.save(localidades);
        return nuevaLocalidad;
    }
}
