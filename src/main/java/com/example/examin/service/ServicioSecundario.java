package com.example.examin.service;

import com.example.examin.model.Jugador;
import com.example.examin.model.Partida;
import com.example.examin.model.nuem.EstadoENUM;
import com.example.examin.repository.JugadorRepository;
import com.example.examin.repository.PartidaRepository;
import com.example.examin.repository.TiroRepository;
import org.springframework.stereotype.Service;

@Service
public class ServicioSecundario {
    private final JugadorRepository jugadorRepository;
    private final PartidaRepository partidaRepository;

    public ServicioSecundario(JugadorRepository jugadorRepository, PartidaRepository partidaRepository, TiroRepository tiroRepository) {
        this.jugadorRepository = jugadorRepository;
        this.partidaRepository = partidaRepository;
    }

    public Partida finalizarPartidaManual(Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId)
                .orElseThrow(() -> new RuntimeException("Partida not found"));

        partida.setEstado(EstadoENUM.FINALIZADA);
        return partidaRepository.save(partida);
    }

    public Jugador recargarSaldo(Long jugadorId, double monto) {
        Jugador jugador = jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("Jugador not found"));

        jugador.setSaldo(jugador.getSaldo() + monto);
        return jugadorRepository.save(jugador);
    }
}
