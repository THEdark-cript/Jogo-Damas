package com.damas.objetos;

public class CreatorOBJT {

    public static Peca criarPedra(Casa casa, Cor cor) {
        Pedra pedra = new Pedra(cor);   // ✅ construtor só com Cor
        pedra.setCasa(casa);            // ✅ vincula à casa depois
        return pedra;
    }

    public static Peca criarDama(Casa casa, Cor cor) {
        Dama dama = new Dama(cor);      // ✅ construtor só com Cor
        dama.setCasa(casa);             // ✅ vincula à casa depois
        return dama;
    }
}
