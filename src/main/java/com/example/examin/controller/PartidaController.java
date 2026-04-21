package com.example.examin.controller;

import com.example.examin.model.Jugador;
import com.example.examin.model.Partida;
import com.example.examin.model.dto.IniciarPartidaDTO;
import com.example.examin.model.dto.RecargarSaldoDTO;
import com.example.examin.service.ServicioPrincipal;
import com.example.examin.service.ServicioSecundario;
import com.example.examin.service.ServicioSimple;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/partidas")
public class PartidaController {
    private final ServicioPrincipal servicioPrincipal;
    private final ServicioSecundario servicioSecundario;
    private final ServicioSimple servicioSimple;

    public PartidaController(ServicioPrincipal servicioPrincipal, ServicioSecundario servicioSecundario, ServicioSimple servicioSimple) {
        this.servicioPrincipal = servicioPrincipal;
        this.servicioSecundario = servicioSecundario;
        this.servicioSimple = servicioSimple;
    }

    @PostMapping("/iniciar")
    public Partida iniciarPartida(@RequestBody IniciarPartidaDTO dto) {
        return servicioPrincipal.iniciarPartida(dto.getJugadorId(), dto.getApuesta());
    }

    @PatchMapping("/{partidaId}/finalizar")
    public Partida finalizarPartidaManual(@PathVariable Long partidaId) {
        return servicioSecundario.finalizarPartidaManual(partidaId);
    }

    @PatchMapping("/jugador/{jugadorId}/recargar")
    public Jugador recargarSaldo(@PathVariable Long jugadorId, @RequestBody RecargarSaldoDTO dto) {
        return servicioSecundario.recargarSaldo(jugadorId, dto.getMonto());
    }

    @GetMapping("/jugador/{jugadorId}")
    public List<Partida> obtenerHistorialPartidas(@PathVariable Long jugadorId) {
        return servicioSimple.obtenerHistorialPartidas(jugadorId);
    }
}
