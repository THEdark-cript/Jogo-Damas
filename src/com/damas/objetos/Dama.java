package com.damas.objetos;

import com.damas.gui.CasaGUI;
import javax.swing.ImageIcon;

/**
 * Representa uma Dama do jogo.
 * Possui uma casa e uma cor associada.
 */
public class Dama implements Peca {

    private Casa casa;
    private final Cor cor;

    public Dama(Cor cor) {
        this.cor = cor;
        // ❌ não chamamos casa.setPeca(this) aqui
    }

    @Override
    public Cor getCor() {
        return cor;
    }

    @Override
    public Casa getCasa() {
        return casa;
    }

    @Override
    public void setCasa(Casa casa) {
        this.casa = casa;
        casa.setPeca(this); // ✅ registra a peça depois da inicialização
    }

    @Override
    public void mover(Casa destino) {
        casa.removerPeca();
        destino.setPeca(this);
        casa = destino;
    }

    @Override
    public boolean isMovimentoValido(Casa destino) {
        int distanciaX = Math.abs(destino.getX() - casa.getX());
        int distanciaY = Math.abs(destino.getY() - casa.getY());
        // Dama pode andar várias casas na diagonal
        return distanciaX == distanciaY;
    }

    @Override
    public void desenhar(CasaGUI casaGUI) {
        if (cor == Cor.BRANCA) {
            casaGUI.setIcon(new ImageIcon(getClass().getResource("/resources/dama_branca.png")));
        } else {
            casaGUI.setIcon(new ImageIcon(getClass().getResource("/resources/dama_vermelha.png")));
        }
    }
}
