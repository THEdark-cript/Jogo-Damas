package com.damas.objetos;

import com.damas.gui.CasaGUI;
import javax.swing.ImageIcon;

/**
 * Representa uma Pedra do jogo.
 * Possui uma casa e uma cor associada.
 */
public class Pedra implements Peca {

    private Casa casa;
    private final Cor cor; // ✅ imutável

    // Construtor apenas inicializa a cor
    public Pedra(Cor cor) {
        this.cor = cor;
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
        int distanciaX = destino.getX() - casa.getX();
        int distanciaY = destino.getY() - casa.getY();
        // Pedra só anda uma casa na diagonal
        return Math.abs(distanciaX) == 1 && Math.abs(distanciaY) == 1;
    }

    @Override
    public void desenhar(CasaGUI casaGUI) {
        if (cor == Cor.BRANCA) {
            casaGUI.setIcon(new ImageIcon(getClass().getResource("/resources/pedra_branca.png")));
        } else {
            casaGUI.setIcon(new ImageIcon(getClass().getResource("/resources/pedra_vermelha.png")));
        }
    }
}
