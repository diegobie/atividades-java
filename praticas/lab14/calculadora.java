import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class calculadora extends JFrame{
    private JButton zero;
    private JButton um;
    private JButton dois;
    private JButton tres;
    private JButton quatro;
    private JButton cinco;
    private JButton seis;
    private JButton sete;
    private JButton oito;
    private JButton nove; 

    private JButton soma;
    private JButton subtrai;
    private JButton divide;
    private JButton multiplica;

    private JButton igual;
    private JButton reseta;

    private JTextField tela;

    private float inicio = 0;
    private String operador = "";
    private boolean podeDigitar = true;
    private boolean deuErro= false;

    public calculadora(){
        setTitle("Calculadora");
        setSize(200, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(null);

        zero= new JButton("0");
        um = new JButton("1");
        dois= new JButton("2");
        tres= new JButton("3");
        quatro= new JButton("4");
        cinco= new JButton("5");
        seis= new JButton("6");
        sete= new JButton("7");
        oito= new JButton("8");
        nove= new JButton("9");
        soma= new JButton("+");
        subtrai= new JButton("-");
        divide= new JButton("/");
        multiplica= new JButton("*");
        igual= new JButton("=");
        reseta= new JButton(" ");
        tela= new JTextField(25);
        tela.setEditable(false);

        add(tela, BorderLayout.NORTH);

        JPanel botoes = new JPanel(new GridLayout(4, 4, 5, 5));
        botoes.add(sete);
        botoes.add(oito);
        botoes.add(nove);
        botoes.add(divide);
        botoes.add(quatro);
        botoes.add(cinco);
        botoes.add(seis);
        botoes.add(multiplica);
        botoes.add(um);
        botoes.add(dois);
        botoes.add(tres);
        botoes.add(subtrai);
        botoes.add(zero);
        botoes.add(reseta);
        botoes.add(igual);
        botoes.add(soma);

        add(botoes, BorderLayout.CENTER);

        Eventos gerenciador = new Eventos();
        zero.addActionListener(gerenciador);
        um.addActionListener(gerenciador);
        dois.addActionListener(gerenciador);
        tres.addActionListener(gerenciador);
        quatro.addActionListener(gerenciador);
        cinco.addActionListener(gerenciador);
        seis.addActionListener(gerenciador);
        sete.addActionListener(gerenciador);
        oito.addActionListener(gerenciador);
        nove.addActionListener(gerenciador);
        
        soma.addActionListener(gerenciador);
        subtrai.addActionListener(gerenciador);
        multiplica.addActionListener(gerenciador);
        divide.addActionListener(gerenciador);
        igual.addActionListener(gerenciador);
        reseta.addActionListener(gerenciador);

        setVisible(true);
    }
    private class Eventos implements ActionListener{

        @Override
        public void actionPerformed(ActionEvent e) {
            String comando = e.getActionCommand();
            deuErro=false;
                if (comando.charAt(0) >= '0' && comando.charAt(0) <= '9') {
                    if (podeDigitar) {
                        tela.setText(comando);
                        podeDigitar = false;
                    } else {
                        tela.setText(tela.getText() + comando);
                    }
            }
            
            //se apertar na tecla de reset
            else if (comando.equals(" ")) {
                tela.setText("");
                inicio = 0;
                operador = "";
                podeDigitar = true;
            }
            //se apertar no =
            else if (comando.equals("=")) {
                
                    float segundoNumero = Float.parseFloat(tela.getText());
                    String resultado = "";

                    switch (operador) {
                        case "+": 
                            resultado = ""+(inicio + segundoNumero); 
                            break;
                        case "-": 
                            resultado = ""+(inicio - segundoNumero); 
                            break;
                        case "*": 
                            resultado =""+(inicio * segundoNumero); 
                            break;
                        case "/": 
                        //se dividir por 0 dá erro
                            if(segundoNumero!=0){
                                resultado = ""+(inicio / segundoNumero);
                            } else{
                                resultado="Erro!";
                                deuErro=true;
                            }
                            
                            break;
                    }
                    //se não der erro, continua a conta usando o resultado
                    if(!deuErro){
                        inicio=Float.parseFloat(resultado);
                    }
                    
                    tela.setText(resultado);
                    
                    operador = "";
                    podeDigitar = true;
                
            }
        
            else {
                if (!tela.getText().isEmpty()) {
                    if(inicio == 0){
                        inicio = Integer.parseInt(tela.getText());
                    }
                    operador = comando;
                    podeDigitar = true;
                }
            }
        }
    
    }
    public static void main(String[] args) {
        new calculadora();
    }
}
