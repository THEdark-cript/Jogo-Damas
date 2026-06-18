package com.damas.objetos;

public class ExecutorMovimento {
    private final Tabuleiro tabuleiro;
    private final GerenciadorTurno turno;
    private final RegrasJogo regras;
    private int jogadasSemComer = 0;

    public ExecutorMovimento(Tabuleiro tabuleiro, GerenciadorTurno turno, RegrasJogo regras) {
        this.tabuleiro = tabuleiro;
        this.turno = turno;
        this.regras = regras;
    }

    public void executar(int origemX, int origemY, int destinoX, int destinoY) {
        Casa origem = tabuleiro.getCasa(origemX, origemY);
        Casa destino = tabuleiro.getCasa(destinoX, destinoY);
        Peca peca = origem.getPeca();

        if (peca != null && peca.isMovimentoValido(destino)) {
            peca.mover(destino);

            // Exemplo simplificado: se não houve captura, incrementa jogadas sem comer
            jogadasSemComer++;

            // Verifica promoção
            if (regras.podePromover(peca, destino)) {
                CreatorOBJT.criarDama(destino, peca.getCor());
            }

            turno.trocarDeVez();
        }
    }

    public int getJogadasSemComer() {
        return jogadasSemComer;
    }
}
