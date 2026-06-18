package com.damas.objetos;

public class RegrasJogo {

    public int verificarGanhador(Jogador jogadorUm, Jogador jogadorDois) {
        if (jogadorUm.getPontos() == 12) return 1;
        if (jogadorDois.getPontos() == 12) return 2;
        return 0;
    }

    public boolean podePromover(Peca peca, Casa destino) {
        if (peca instanceof Pedra) {
            if (peca.getCor() == Cor.BRANCA && destino.getY() == 7) return true;
            if (peca.getCor() == Cor.VERMELHA && destino.getY() == 0) return true;
        }
        return false;
    }
}
