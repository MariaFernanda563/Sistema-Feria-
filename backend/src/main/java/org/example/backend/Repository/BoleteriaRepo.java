package org.example.backend.Repository;

import org.example.backend.Models.Boleteria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoleteriaRepo extends JpaRepository<Boleteria,Long> {
}
