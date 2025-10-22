package org.example.backend.Repository;

import org.example.backend.Models.Localidades;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocalidadesRepo extends JpaRepository<Localidades,Long> {
}
