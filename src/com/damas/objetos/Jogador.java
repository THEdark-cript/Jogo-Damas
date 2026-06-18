package com.damas.objetos;

/**
 * Jogador, recebe um nome e armazena os pontos
 * @author João Victor da S. Cirilo
 */
public class Jogador {
    public static final String DEFAULT_NAME = "Anônimo";
    
    private final String nome;
    private int pontos;

    public Jogador(String nome) {
        this.nome = validarNome(nome) ? nome : DEFAULT_NAME;
        pontos = 0;
    }

    // ✅ simplificado, sem if redundante
    private boolean validarNome(String nome) {
        return nome.length() <= 16;
    }

    public void addPonto() {
        pontos++;
    }

    public void addPonto(int pontos) {
        this.pontos += pontos;
    }

    public int getPontos() {
        return pontos;
    }

    public String getNome() {
        return nome;
    }

    // Nome é final, então não pode ser alterado
    public void setNome(String nome) {
        // Método mantido apenas para compatibilidade, mas não altera nada
    }
}
