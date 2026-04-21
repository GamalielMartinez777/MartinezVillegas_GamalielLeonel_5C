package com.example.examin.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IniciarPartidaDTO {
    private Long jugadorId;
    private double apuesta;
}
