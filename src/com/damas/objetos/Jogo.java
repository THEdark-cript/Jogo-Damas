package com.damas.objetos;

public class Jogo {
    private final Tabuleiro tabuleiro;
    private final Jogador jogadorUm;
    private final Jogador jogadorDois;
    private final GerenciadorTurno turno;
    private final RegrasJogo regras;
    private final ExecutorMovimento executor;

    public Jogo() {
        this.tabuleiro = new Tabuleiro();
        this.jogadorUm = new Jogador("Branco");
        this.jogadorDois = new Jogador("Vermelho");
        this.turno = new GerenciadorTurno(jogadorUm, jogadorDois);
        this.regras = new RegrasJogo();
        this.executor = new ExecutorMovimento(tabuleiro, turno, regras);
        inicializarPecas();
    }

    private void inicializarPecas() {
        // Posiciona peças brancas (linhas 0 a 2)
        for (int y = 0; y < 3; y++) {
            for (int x = 0; x < 8; x++) {
                if ((x + y) % 2 != 0) {
                    Casa casa = tabuleiro.getCasa(x, y);
                    CreatorOBJT.criarPedra(casa, Cor.BRANCA);
                }
            }
        }
        // Posiciona peças vermelhas (linhas 5 a 7)
        for (int y = 5; y < 8; y++) {
            for (int x = 0; x < 8; x++) {
                if ((x + y) % 2 != 0) {
                    Casa casa = tabuleiro.getCasa(x, y);
                    CreatorOBJT.criarPedra(casa, Cor.VERMELHA);
                }
            }
        }
    }

    public void moverPeca(int origemX, int origemY, int destinoX, int destinoY) {
        executor.executar(origemX, origemY, destinoX, destinoY);
    }

    public int getGanhador() {
        return regras.verificarGanhador(jogadorUm, jogadorDois);
    }

    public Tabuleiro getTabuleiro() { return tabuleiro; }
    public Jogador getJogadorUm() { return jogadorUm; }
    public Jogador getJogadorDois() { return jogadorDois; }
    public int getVez() { return turno.getVezAtual(); }
    public int getJogadasSemComer() { return executor.getJogadasSemComer(); }

    @Override
    public String toString() {
        return "Jogo{" +
                "vez=" + getVez() +
                ", jogadasSemComer=" + getJogadasSemComer() +
                ", jogadorUm=" + jogadorUm.getNome() + " (" + jogadorUm.getPontos() + ")" +
                ", jogadorDois=" + jogadorDois.getNome() + " (" + jogadorDois.getPontos() + ")" +
                "}";
    }
}
