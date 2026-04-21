package com.example.examin.repository;

import com.example.examin.model.Partida;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PartidaRepository extends JpaRepository<Partida,Long> {
    List<Partida> findByJugadorId(Long jugadorId);
}
