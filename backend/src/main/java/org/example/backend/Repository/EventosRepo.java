package org.example.backend.Repository;

import org.example.backend.Models.Eventos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EventosRepo extends JpaRepository<Eventos, Long> {
}
