package org.example.backend.Service;

import org.example.backend.Models.Boleteria;
import org.example.backend.Repository.BoleteriaRepo;
import org.springframework.stereotype.Service;

@Service
public class BoleteriaService {
    private final BoleteriaRepo repo;

    //constructor
    public BoleteriaService(BoleteriaRepo repo) {
        this.repo = repo;
    }

    public Boleteria crear(Boleteria boleteria){
        return repo.save(boleteria);
    }
}
