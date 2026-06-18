package com.damas.objetos;

public class GerenciadorTurno {
    private final Jogador  jogadorUm;
    private final Jogador jogadorDois;
    private int vezAtual; // 1 = jogadorUm, 2 = jogadorDois

    public GerenciadorTurno(Jogador jogadorUm, Jogador jogadorDois) {
        this.jogadorUm = jogadorUm;
        this.jogadorDois = jogadorDois;
        this.vezAtual = 1;
    }

    public int getVezAtual() {
        return vezAtual;
    }

    public Jogador getJogadorAtual() {
        return vezAtual == 1 ? jogadorUm : jogadorDois;
    }

    public void trocarDeVez() {
        vezAtual = (vezAtual == 1) ? 2 : 1;
    }
}
