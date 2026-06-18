package com.damas.gui;

import com.damas.objetos.Jogo;
import java.awt.*;
import javax.swing.*;

public class JanelaPrincipal extends JFrame {

    private Jogo jogo;
    private boolean primeiroClique = true;
    private CasaGUI origem;
    private final TabuleiroGUI tabuleiroGUI;

    public JanelaPrincipal() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Jogo de Damas");

        // Tabuleiro
        tabuleiroGUI = new TabuleiroGUI(this);
        add(tabuleiroGUI, BorderLayout.CENTER);

        // Menu
        setJMenuBar(criarMenu());

        // Inicializa jogo
        criarNovoJogo();

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JMenuBar criarMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Jogo");

        JMenuItem novo = new JMenuItem("Novo");
        novo.addActionListener(e -> criarNovoJogo());
        menu.add(novo);

        menu.addSeparator();

        JMenuItem status = new JMenuItem("Status");
        status.addActionListener(e -> JOptionPane.showMessageDialog(this, jogo.toString()));
        menu.add(status);

        menu.addSeparator();

        JMenuItem sair = new JMenuItem("Sair");
        sair.addActionListener(e -> dispose());
        menu.add(sair);

        menuBar.add(menu);
        return menuBar;
    }

    public void reagir(CasaGUI clicada) {
        if (primeiroClique) {
            if (clicada.possuiPeca()) {
                origem = clicada;
                origem.destacar();
                primeiroClique = false;
            } else {
                JOptionPane.showMessageDialog(this, "Clique em uma peça.");
            }
        } else {
            jogo.moverPeca(
                origem.getPosicaoX(), origem.getPosicaoY(),
                clicada.getPosicaoX(), clicada.getPosicaoY()
            );
            origem.atenuar();
            primeiroClique = true;
            atualizar();
            verificarFimDeJogo();
        }
    }

    private void criarNovoJogo() {
        if (!primeiroClique && origem != null) {
            origem.atenuar();
        }
        primeiroClique = true;
        origem = null;
        jogo = new Jogo();
        atualizar();
    }

    private void atualizar() {
        tabuleiroGUI.atualizar(jogo);
    }

    private void verificarFimDeJogo() {
        int ganhador = jogo.getGanhador();
        if (ganhador == 1) {
            JOptionPane.showMessageDialog(this, "FIM DE JOGO!\n" + jogo.getJogadorUm().getNome() + " venceu!");
            criarNovoJogo();
        } else if (ganhador == 2) {
            JOptionPane.showMessageDialog(this, "FIM DE JOGO!\n" + jogo.getJogadorDois().getNome() + " venceu!");
            criarNovoJogo();
        }
    }
}
