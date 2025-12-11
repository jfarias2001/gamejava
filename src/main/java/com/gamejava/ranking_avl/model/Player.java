package com.gamejava.ranking_avl.model;

public class Player implements Comparable<Player> {

    private Long id;
    private String nome;
    private int pontuacao;

    public Player() {}

    public Player(Long id, String nome, int pontuacao) {
        this.id = id;
        this.nome = nome;
        this.pontuacao = pontuacao;
    }

    @Override
    public int compareTo(Player other) {
        int cmp = Integer.compare(other.pontuacao, this.pontuacao);
        if (cmp != 0) return cmp;
        return Long.compare(this.id, other.id);
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getPontuacao() { return pontuacao; }
    public void setPontuacao(int pontuacao) { this.pontuacao = pontuacao; }
}
