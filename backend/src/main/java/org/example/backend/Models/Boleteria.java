package org.example.backend.Models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "boleteria")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Boleteria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "id_evento")
    private Eventos evento;

    @Column(nullable = false)
    private String localidad;

    @Column(nullable = false)
    private Double valor;

    @Column(nullable = false)
    private Long cantidad;
}
