package com.example.examin.model;

import com.example.examin.model.nuem.EstadoENUM;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "partidas")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Partida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_partida")
    private long id;

    @Column(name = "fecha")
    private Date fecha;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoENUM estado;

    @Column(name = "apuesta")
    private double apuesta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_jugador")
    private Jugador jugador;
}
