package com.example.examin.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "jugadores")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_jugador")
    private long id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "saldo")
    private double saldo;

    @Column(name = "activo")
    private boolean activo;
}
