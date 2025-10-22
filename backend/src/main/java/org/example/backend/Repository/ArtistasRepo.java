package org.example.backend.Repository;

import org.example.backend.Models.Artistas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtistasRepo extends JpaRepository<Artistas,Long> {
}
