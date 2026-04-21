package com.example.examin.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tiros")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Tiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tiro")
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_partida")
    private Partida partida;

    @Column(name = "valorDado1")
    private int valorDado1;

    @Column(name = "valorDado2")
    private int valorDado2;

    @Column(name = "suma")
    private int suma;

    @Column(name = "es_ganador")
    private boolean esGanador;
}
