

import java.awt.GridLayout;
import javax.swing.JPanel;

public class Tabuleiro extends JPanel{
    private PecaMelhor[][] tabuleiro;

    public Tabuleiro(){
        setLayout(new GridLayout(8,8));
        tabuleiro = new PecaMelhor[8][8];
        for(int i=0; i<8; i++){
            for(int j=0;j<8;j++){
                tabuleiro[j][i]=new PecaMelhor();
                add(tabuleiro[j][i]);
            }
        }
        tabuleiro[3][3].setEstado(Estado.BRANCO);
        tabuleiro[4][4].setEstado(Estado.BRANCO);
        tabuleiro[3][4].setEstado(Estado.PRETO);
        tabuleiro[4][3].setEstado(Estado.PRETO);
    }
}
