import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Date;

public class Janela extends JFrame {
    JLabel tituloJLabel, midiaJLabel, filmeJLabel, softwareJLabel, diretorJLabel, dataJLabel, distribuidorJLabel,
            versaoJLabel, plataformaJLabel;
    JTextField titulotxt, midiatxt, diretortxt, datatxt, distribuidortxt, versaotxt, plataformatxt;
    JRadioButton filmeRadioButton, softwareRadioButton;
    JButton adicionarJButton, limparJButton;
    ButtonGroup grupo;
    ArrayList<Gravacao> lista;

    public Janela() {
        tituloJLabel = new JLabel("titulo");
        midiaJLabel = new JLabel("midia");
        filmeJLabel = new JLabel("FIlme");
        softwareJLabel = new JLabel("software");
        diretorJLabel = new JLabel("diretor");
        dataJLabel = new JLabel("data");
        distribuidorJLabel = new JLabel("distribuidor");
        versaoJLabel = new JLabel("versao");
        plataformaJLabel = new JLabel("plataforma");

        titulotxt = new JTextField(15);
        midiatxt = new JTextField(15);
        diretortxt = new JTextField(15);
        datatxt = new JTextField(15);
        distribuidortxt = new JTextField(15);
        versaotxt = new JTextField(15);
        plataformatxt = new JTextField(15);

        filmeRadioButton = new JRadioButton();
        softwareRadioButton = new JRadioButton();

        grupo = new ButtonGroup();

        lista = new ArrayList<Gravacao>();
        adicionarJButton = new JButton("Adicionar");
        limparJButton = new JButton("Limpar");

        JPanel grid = new JPanel();
        grid.setLayout(new GridLayout(10, 2));
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        grupo.add(filmeRadioButton);
        grupo.add(softwareRadioButton);
        grid.add(tituloJLabel);
        grid.add(titulotxt);
        grid.add(midiaJLabel);
        grid.add(midiatxt);
        grid.add(filmeJLabel);
        grid.add(filmeRadioButton);
        grid.add(softwareJLabel);
        grid.add(softwareRadioButton);
        grid.add(diretorJLabel);
        grid.add(diretortxt);
        grid.add(dataJLabel);
        grid.add(datatxt);
        grid.add(distribuidorJLabel);
        grid.add(distribuidortxt);
        grid.add(versaoJLabel);
        grid.add(versaotxt);
        grid.add(plataformaJLabel);
        grid.add(plataformatxt);
        grid.add(adicionarJButton);
        grid.add(limparJButton);
        add(grid);

        ActionListener escutador = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == adicionarJButton) {
                    if (filmeRadioButton.isSelected()) {
                        //erro por causa de tipo das variáveis
                        //lista.add(new Filme(titulotxt.getText(), midiatxt.getText(),diretortxt.getText(), Date.parse(datatxt.getText()),distribuidortxt.getText()));
                    }
                }
                if (e.getSource() == limparJButton) {
                    titulotxt.setText("");
                    midiatxt.setText("");
                    diretortxt.setText("");
                    datatxt.setText("");
                    distribuidortxt.setText("");
                    versaotxt.setText("");
                    plataformatxt.setText("");
                    grupo.clearSelection();
                }
                if (e.getSource() == filmeRadioButton) {
                    versaotxt.setEnabled(false);
                    plataformatxt.setEnabled(false);

                    diretortxt.setEnabled(true);
                    datatxt.setEnabled(true);
                    distribuidortxt.setEnabled(true);
                }
                if (e.getSource() == softwareRadioButton) {
                    diretortxt.setEnabled(false);
                    datatxt.setEnabled(false);
                    distribuidortxt.setEnabled(false);

                    versaotxt.setEnabled(true);
                    plataformatxt.setEnabled(true);
                }
            }
        };
        filmeRadioButton.addActionListener(escutador);
        softwareRadioButton.addActionListener(escutador);
        limparJButton.addActionListener(escutador);
        adicionarJButton.addActionListener(escutador);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Janela();
    }

}
