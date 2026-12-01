import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class converter extends JFrame {

    private JTextField celsius;
    private JButton botao;
    private JLabel resultado;

    public converter() {
        setTitle("Converter temperatura");
        setSize(250, 130);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JLabel texto = new JLabel("celsius");
        celsius = new JTextField(10);
        botao = new JButton("converter");
        resultado = new JLabel("Farenheit");

        add(celsius);
        add(texto);
        add(botao);
        add(resultado);

        botao.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                converterCelsiusFarenheit();
            }
        });    
        setVisible(true);
    }
    
    private void converterCelsiusFarenheit() {
        
            float valorCelsius = Float.parseFloat(celsius.getText());   
            double fahrenheit = valorCelsius * 1.8 + 32;
            resultado.setText(String.format("%.2f fahrenheit", fahrenheit));
            
    }

    public static void main(String[] args) {
        new converter(); 
    }
}
