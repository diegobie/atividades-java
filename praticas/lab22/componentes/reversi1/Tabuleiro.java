package reversi1;

import java.awt.GridLayout;
import javax.swing.JPanel;

public class Tabuleiro extends JPanel{
    private Peca[][] tabuleiro;

    public Tabuleiro(){
        setLayout(new GridLayout(8,8));
        tabuleiro = new Peca[8][8];
        for(int i=0; i<8; i++){
            for(int j=0;j<8;j++){
                tabuleiro[j][i]=new Peca();
                add(tabuleiro[j][i]);
            }
        }
        tabuleiro[3][3].setEstado(Estado.BRANCO);
        tabuleiro[4][4].setEstado(Estado.BRANCO);
        tabuleiro[3][4].setEstado(Estado.PRETO);
        tabuleiro[4][3].setEstado(Estado.PRETO);
    }
}
