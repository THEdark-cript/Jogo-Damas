package com.damas.objetos;

import com.damas.gui.CasaGUI;
import javax.swing.ImageIcon;

public class Pedra extends Peca {
    public Pedra(Cor cor) {
        super(cor);
    }

    @Override
    public boolean isMovimentoValido(Casa destino) {
        int dx = destino.getX() - getCasa().getX();
        int dy = destino.getY() - getCasa().getY();
        return Math.abs(dx) == 1 && Math.abs(dy) == 1;
    }

    @Override
    public void mover(Casa destino) {
        getCasa().removerPeca();
        destino.setPeca(this);
        setCasa(destino);
    }

    @Override
    public void desenhar(CasaGUI casaGUI) {
        if (getCor() == Cor.BRANCA) {
            casaGUI.setIcon(new ImageIcon(getClass().getResource("/resources/pedra_branca.png")));
        } else {
            casaGUI.setIcon(new ImageIcon(getClass().getResource("/resources/pedra_vermelha.png")));
        }
    }
}
