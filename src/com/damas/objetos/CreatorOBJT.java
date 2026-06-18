package com.damas.objetos;

public class CreatorOBJT {

    public static Peca criarPedra(Casa casa, Cor cor) {
        Pedra pedra = new Pedra(cor);   
        pedra.setCasa(casa);           
        return pedra;
    }

    public static Peca criarDama(Casa casa, Cor cor) {
        Dama dama = new Dama(cor);      
        dama.setCasa(casa);            
        return dama;
    }
}
