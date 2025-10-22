package org.example.backend.Service;

import org.example.backend.Models.Eventos;
import org.example.backend.Repository.EventosRepo;
import org.springframework.stereotype.Service;

@Service
public class EventosService {
    private final EventosRepo repo;

    public EventosService(EventosRepo repo) {
        this.repo = repo;
    }

    public Eventos crear(Eventos evento){
        return repo.save(evento);
    }
}
