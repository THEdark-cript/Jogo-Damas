package com.damas.objetos;

/**
 * Representa o tabuleiro do jogo de damas.
 * Responsável por armazenar as 64 casas.
 */
public class Tabuleiro {

    public static final int MAX_LINHAS = 8;
    public static final int MAX_COLUNAS = 8;

    private final Casa[][] casas;

    public Tabuleiro() {
        casas = new Casa[MAX_LINHAS][MAX_COLUNAS];
        inicializarCasas();
    }

    /**
     * Inicializa todas as casas do tabuleiro.
     */
    private void inicializarCasas() {
        for (int x = 0; x < MAX_LINHAS; x++) {
            for (int y = 0; y < MAX_COLUNAS; y++) {
                casas[x][y] = new Casa(x, y);
            }
        }
    }

    /**
     * Retorna a casa na posição (x, y).
     * Lança exceção se as coordenadas forem inválidas.
     *
     * @param x linha
     * @param y coluna
     * @return Casa na posição solicitada
     */
    public Casa getCasa(int x, int y) {
        validarCoordenadas(x, y);
        return casas[x][y];
    }

    /**
     * Verifica se as coordenadas estão dentro dos limites do tabuleiro.
     */
    private void validarCoordenadas(int x, int y) {
        if (x < 0 || x >= MAX_LINHAS || y < 0 || y >= MAX_COLUNAS) {
            throw new IllegalArgumentException("Coordenadas fora do tabuleiro: (" + x + "," + y + ")");
        }
    }
}
