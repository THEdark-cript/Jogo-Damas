package com.damas.objetos;

import com.damas.gui.CasaGUI;
import javax.swing.ImageIcon;

public class Dama extends Peca {
    public Dama(Cor cor) {
        super(cor);
    }

    @Override
    public boolean isDama() {
        return true;
    }

    @Override
    public boolean isMovimentoValido(Casa destino) {
        int dx = destino.getX() - getCasa().getX();
        int dy = destino.getY() - getCasa().getY();
        return Math.abs(dx) == Math.abs(dy); 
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
            casaGUI.setIcon(new ImageIcon(getClass().getResource("/resources/dama_branca.png")));
        } else {
            casaGUI.setIcon(new ImageIcon(getClass().getResource("/resources/dama_vermelha.png")));
        }
    }
}
