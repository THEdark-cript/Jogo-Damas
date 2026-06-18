package com.damas.gui;

import com.damas.objetos.*;
import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;

public class TabuleiroGUI extends JPanel {

    private final JanelaPrincipal janela;
    private final CasaGUI[][] casas;
    private final Color COR_CLARA = new Color(255, 255, 250);
    private final Color COR_ESCURA = new Color(87, 168, 124);

    public TabuleiroGUI(JanelaPrincipal janela) {
        this.janela = janela;
        this.casas = new CasaGUI[8][8];
        setLayout(new GridLayout(8, 8));
        criarCasas();
    }

    private void criarCasas() {
        for (int y = 7; y >= 0; y--) {
            for (int x = 0; x < 8; x++) {
                Color cor = calcularCor(x, y);
                ActionListener listener = e -> janela.reagir((CasaGUI) e.getSource());
                CasaGUI casa = new CasaGUI(x, y, cor, listener);
                casas[x][y] = casa;
                add(casa);
            }
        }
    }

    private Color calcularCor(int x, int y) {
        return (x + y) % 2 == 0 ? COR_CLARA : COR_ESCURA;
    }

    public void atualizar(Jogo jogo) {
        Tabuleiro tabuleiro = jogo.getTabuleiro();
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                CasaGUI casaGUI = casas[x][y];
                Casa casa = tabuleiro.getCasa(x, y);
                Peca peca = casa.getPeca();

                if (peca != null) {
                    casaGUI.desenhar(peca); // polimorfismo resolve qual ícone usar
                } else {
                    casaGUI.apagarPeca();
                }
            }
        }
    }

    public JanelaPrincipal getJanela() {
        return janela;
    }
}
