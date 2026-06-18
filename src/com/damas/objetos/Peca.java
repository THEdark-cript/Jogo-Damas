package com.damas.objetos;

import com.damas.gui.CasaGUI;

public interface Peca {
    Cor getCor();
    Casa getCasa();
    void setCasa(Casa casa);
    void desenhar(CasaGUI casaGUI);
    boolean isMovimentoValido(Casa destino);
    void mover(Casa destino);
}
