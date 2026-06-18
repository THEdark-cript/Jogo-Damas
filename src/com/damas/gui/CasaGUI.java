package com.damas.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

import com.damas.objetos.Peca;

public class CasaGUI extends JButton {
    private final int x;
    private final int y;
    private final Color corFundo;

    private final Color COR_DESTAQUE = new Color(0, 1, 0, 0.4f);

    public CasaGUI(int x, int y, Color corFundo, ActionListener listener) {
        this.x = x;
        this.y = y;
        this.corFundo = corFundo;

        setIcon(null);
        setBackground(corFundo);
        setOpaque(false);
        setBorder(BorderFactory.createLineBorder(corFundo, 1));
        setContentAreaFilled(false);

        addActionListener(listener);
    }

    public int getPosicaoX() { return x; }
    public int getPosicaoY() { return y; }

    // Método genérico com polimorfismo
    public void desenhar(Peca peca) {
        if (peca != null) {
            peca.desenhar(this); // cada peça decide como se desenhar
        } else {
            apagarPeca();
        }
    }

    public void apagarPeca() {
        setIcon(null);
    }

    public boolean possuiPeca() {
        return getIcon() != null;
    }

    public void destacar() {
        setBackground(COR_DESTAQUE);
    }

    public void atenuar() {
        setBackground(corFundo);
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(getBackground());
        g.fillRect(0, 0, getWidth(), getHeight());
        super.paintComponent(g);
    }
}
