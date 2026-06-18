package com.damas.objetos;

/**
 * Representa uma Casa do tabuleiro.
 * Possui uma posição (x,y) e pode conter uma Peça.
 */
public class Casa {
    private final int x;
    private final int y;
    private Peca peca; // agora genérico, aceita Pedra, Dama ou qualquer outra peça

    public Casa(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Posiciona uma peça nesta casa.
     */
    public void setPeca(Peca peca) {
        this.peca = peca;
    }

    /**
     * Remove a peça posicionada nesta casa, se houver.
     */
    public void removerPeca() {
        this.peca = null;
    }

    /**
     * @return a peça posicionada nesta Casa, ou null se estiver livre.
     */
    public Peca getPeca() {
        return peca;
    }

    /**
     * @return true se existe uma peça nesta casa, caso contrário false.
     */
    public boolean possuiPeca() {
        return peca != null;
    }

    public int getX() { return x; }
    public int getY() { return y; }
}
