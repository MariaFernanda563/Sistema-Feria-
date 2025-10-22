package org.example.backend.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "eventos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Eventos {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String descripcion;

    @Column(columnDefinition = "DATE")
    private LocalDateTime fechaInicio;

    @Column(columnDefinition = "DATE")
    private LocalDateTime fechaFin;

    @Column(nullable = false)
    private String municipio;

    @Column(nullable = false)
    private String departamento;

    @ManyToMany(cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    @JoinTable(name = "eventosArtistas",
            joinColumns = @JoinColumn(name = "eventos_id"),
            inverseJoinColumns = @JoinColumn(name = "Artistas_id"))
    private List<Artistas> cursos = new ArrayList<>();

}
