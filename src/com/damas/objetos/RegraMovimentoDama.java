package com.damas.objetos;

public class RegraMovimentoDama implements RegraMovimento {
    @Override
    public boolean isMovimentoValido(Casa origem, Casa destino) {
        int dx = Math.abs(destino.getX() - origem.getX());
        int dy = Math.abs(destino.getY() - origem.getY());
        return dx == dy; // pode andar várias casas na diagonal
    }
}
