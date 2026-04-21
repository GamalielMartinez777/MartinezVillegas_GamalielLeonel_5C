package com.example.examin.service;

import com.example.examin.model.Partida;
import com.example.examin.repository.JugadorRepository;
import com.example.examin.repository.PartidaRepository;
import com.example.examin.repository.TiroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioSimple {
    private final PartidaRepository partidaRepository;

    public ServicioSimple(JugadorRepository jugadorRepository, PartidaRepository partidaRepository, TiroRepository tiroRepository) {
        this.partidaRepository = partidaRepository;
    }

    public List<Partida> obtenerHistorialPartidas(Long jugadorId) {
        return partidaRepository.findByJugadorId(jugadorId);
    }
}
