package com.gamejava.ranking_avl.service;

import com.gamejava.ranking_avl.datastructure.AVLTree;
import com.gamejava.ranking_avl.model.Player;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PlayerService {

    private final AVLTree<Player> ranking = new AVLTree<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    private final Map<Long, Player> playersById = new HashMap<>();

    public Player adicionarJogador(String nome, int pontuacao) {
        Long id = idGenerator.getAndIncrement();
        Player p = new Player(id, nome, pontuacao);
        ranking.insert(p);
        playersById.put(id, p);
        return p;
    }

    public List<Player> listarRanking() {
        return ranking.inOrder();
    }

    public boolean removerJogador(Long id) {
        Player p = playersById.remove(id);
        if (p == null) {
            return false;
        }
        ranking.remove(p);
        return true;
    }

    // (opcional) busca por nome
    public List<Player> buscarPorNome(String nome) {
        return playersById.values().stream()
                .filter(p -> p.getNome().toLowerCase().contains(nome.toLowerCase()))
                .sorted()
                .toList();
    }
}
