package com.damas.objetos;

import com.damas.gui.CasaGUI;

public abstract class Peca {
    private final Cor cor;
    private Casa casa;

    public Peca(Cor cor) {
        this.cor = cor;
    }

    public Cor getCor() {
        return cor;
    }

    public Casa getCasa() {
        return casa;
    }

    public void setCasa(Casa casa) {
        this.casa = casa;
    }

    public boolean isDama() {
        return false;
    }

    public abstract void desenhar(CasaGUI casaGUI);
    public abstract boolean isMovimentoValido(Casa destino);
    public abstract void mover(Casa destino);
}
