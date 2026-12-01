import java.util.Random;
import javax.swing.*;

public class JogoAdivinhaNumero extends JFrame{

    public JogoAdivinhaNumero() {
        setTitle("Jogo adivinha numeros");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        int palpite = 0,
                sorteado,
                tentativas = 0;
                
        Random geradorDeAleatorios = new Random();
        //mudei para 10 para ficar mais fácil de testar
        sorteado = geradorDeAleatorios.nextInt(10) + 1;
        JOptionPane.showMessageDialog(null, "Numero entre 1 e 10 sorteado");
        

        do {
            String entrada = JOptionPane.showInputDialog(null, "Número de tentativas atuais:"+tentativas + "\nQual o palpite:");
            palpite = Integer.parseInt(entrada);
            tentativas++;
            dica(palpite, sorteado, tentativas);
        } while (palpite != sorteado);
        
    }

    public void dica(int palpite, int numero, int tentativas) {
        if (palpite > numero) {
            JOptionPane.showMessageDialog(null, "palpite é maior que numero sorteado");
        } else {
            if (palpite < numero) {
                JOptionPane.showMessageDialog(null, "palpite é menor que numero sorteado");
            } else {
                JOptionPane.showMessageDialog(null, "Parabens, vc acertou o numero em "+ tentativas +" tentativas", "Voce ganhou", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        JogoAdivinhaNumero jogo = new JogoAdivinhaNumero();

    }

}