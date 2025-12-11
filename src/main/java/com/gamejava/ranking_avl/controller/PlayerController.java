package com.gamejava.ranking_avl.controller;

import com.gamejava.ranking_avl.model.Player;
import com.gamejava.ranking_avl.model.PlayerRequest;
import com.gamejava.ranking_avl.service.PlayerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {

    private final PlayerService service;

    public PlayerController(PlayerService service) {
        this.service = service;
    }

    @PostMapping
    public Player criar(@RequestBody PlayerRequest request) {
        return service.adicionarJogador(request.getNome(), request.getPontuacao());
    }

    @GetMapping("/ranking")
    public List<Player> ranking() {
        return service.listarRanking();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        boolean removido = service.removerJogador(id);
        if (removido) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public List<Player> buscarPorNome(@RequestParam String nome) {
        return service.buscarPorNome(nome);
    }
}
