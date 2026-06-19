package com.damas.objetos;


public interface Peca {

    void mover(Casa destino);

    boolean isMovimentoValido(Casa destino);

    boolean podeMoverSemCaptura(Casa destino);

    CorPeca getCor();

    TipoPeca getTipo();
}