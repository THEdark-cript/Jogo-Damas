package com.damas.objetos;

public class ExecutorMovimento {
    private final Tabuleiro tabuleiro;
    private final GerenciadorTurno turno;
    private final RegrasJogo regras;
    private int jogadasSemComer = 0;

    public ExecutorMovimento(Tabuleiro tabuleiro, GerenciadorTurno turno, RegrasJogo regras) {
        this.tabuleiro = tabuleiro;
        this.turno = turno;
        this.regras = regras;
    }

    public void executar(int origemX, int origemY, int destinoX, int destinoY) {
        Casa origem = tabuleiro.getCasa(origemX, origemY);
        Casa destino = tabuleiro.getCasa(destinoX, destinoY);
        Peca peca = origem.getPeca();

        if (peca != null && peca.isMovimentoValido(destino)) {
           
            if (Math.abs(destinoX - origemX) == 2 && Math.abs(destinoY - origemY) == 2) {
                int meioX = (origemX + destinoX) / 2;
                int meioY = (origemY + destinoY) / 2;
                Casa casaMeio = tabuleiro.getCasa(meioX, meioY);

                if (casaMeio.getPeca() != null && casaMeio.getPeca().getCor() != peca.getCor()) {
                    casaMeio.setPeca(null);
                    jogadasSemComer = 0;    
                }
            } else {
                jogadasSemComer++; 
            }

           
            peca.mover(destino);

            
            if (regras.podePromover(peca, destino)) {
                CreatorOBJT.criarDama(destino, peca.getCor());
            }

           
            turno.trocarDeVez();
        }
    }

    public int getJogadasSemComer() {
        return jogadasSemComer;
    }
}
