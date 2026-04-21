package com.example.examin.service;

import com.example.examin.model.Jugador;
import com.example.examin.model.Partida;
import com.example.examin.model.Tiro;
import com.example.examin.model.nuem.EstadoENUM;
import com.example.examin.repository.JugadorRepository;
import com.example.examin.repository.PartidaRepository;
import com.example.examin.repository.TiroRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Random;

@Service
public class ServicioPrincipal {
    private final JugadorRepository jugadorRepository;
    private final PartidaRepository partidaRepository;
    private final TiroRepository tiroRepository;
    private final Random random = new Random();

    public ServicioPrincipal(JugadorRepository jugadorRepository, PartidaRepository partidaRepository, TiroRepository tiroRepository) {
        this.jugadorRepository = jugadorRepository;
        this.partidaRepository = partidaRepository;
        this.tiroRepository = tiroRepository;
    }

    public Partida iniciarPartida(Long jugadorId, double apuesta) {
        Jugador jugador = jugadorRepository.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("No existe el jugador D:"));

        if (!jugador.isActivo()) {
            throw new RuntimeException("Jugador inactivo :(");
        }

        if (jugador.getSaldo() < apuesta) {
            throw new RuntimeException("Saldo insuficiente papu");
        }

        jugador.setSaldo(jugador.getSaldo() - apuesta);
        jugadorRepository.save(jugador);

        Partida partida = Partida.builder()
                .fecha(new Date())
                .estado(EstadoENUM.EN_JUEGO)
                .apuesta(apuesta)
                .jugador(jugador)
                .build();

        return partidaRepository.save(partida);
    }

    public Tiro realizarTiro(Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId)
                .orElseThrow(() -> new RuntimeException("No se encontró la partida :("));

        if (partida.getEstado() != EstadoENUM.EN_JUEGO) {
            throw new RuntimeException("La partida no está jugando");
        }

        int valorDado1 = random.nextInt(6) + 1;
        int valorDado2 = random.nextInt(6) + 1;
        int suma = valorDado1 + valorDado2;

        boolean gana = suma == 7 || suma == 11;
        boolean pierde = suma == 2 || suma == 3 || suma == 12;

        if (gana) {
            partida.setEstado(EstadoENUM.FINALIZADA);
            Jugador jugador = partida.getJugador();
            jugador.setSaldo(jugador.getSaldo() + (partida.getApuesta() * 2));
            jugadorRepository.save(jugador);
            partidaRepository.save(partida);
        } else if (pierde) {
            partida.setEstado(EstadoENUM.FINALIZADA);
            partidaRepository.save(partida);
        }

        Tiro tiro = new Tiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(valorDado1);
        tiro.setValorDado2(valorDado2);
        tiro.setSuma(suma);
        tiro.setEsGanador(gana);

        return tiroRepository.save(tiro);
    }
}
