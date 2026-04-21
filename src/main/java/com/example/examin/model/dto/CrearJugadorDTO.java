package com.example.examin.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrearJugadorDTO {
    private String nombre;
    private double saldo;
    private boolean activo;
}
