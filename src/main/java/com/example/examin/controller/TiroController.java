package com.example.examin.controller;

import com.example.examin.model.Tiro;
import com.example.examin.service.ServicioPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tiros")
public class TiroController {
    private final ServicioPrincipal servicioPrincipal;

    public TiroController(ServicioPrincipal servicioPrincipal) {
        this.servicioPrincipal = servicioPrincipal;
    }

    @PostMapping("/{partidaId}")
    public Tiro realizarTiro(@PathVariable Long partidaId) {
        return servicioPrincipal.realizarTiro(partidaId);
    }
}
