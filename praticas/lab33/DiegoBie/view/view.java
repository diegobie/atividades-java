package view;

import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;


public class view extends JFrame{
    public JLabel lblMatricula, lblNome, lblSerie, lblCurso;
	public JTextField txtMatricula, txtNome, txtSerie, txtCurso;
	public JButton btnProximo, btnAnterior;

    public view(){
        
        montaJanela();
        this.setSize(new Dimension(320, 180));
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		
		this.setLocationRelativeTo(null);
		this.setVisible(true);
    }
    private void montaJanela() {

		lblMatricula = new JLabel("Matricula");
		txtMatricula = new JTextField(20);

		lblNome = new JLabel("Nome");
		txtNome = new JTextField(22);

		lblSerie = new JLabel("Serie");
		txtSerie = new JTextField(3);

		lblCurso = new JLabel("Curso");
		txtCurso = new JTextField(15);

		btnProximo = new JButton("Next");
		btnProximo.setPreferredSize(new Dimension(130, 26));
		
		
		btnAnterior = new JButton("Previus");
		btnAnterior.setPreferredSize(new Dimension(130, 26));
		
		// this.setLayout();

		Box painel = Box.createVerticalBox();

		Component box = Box.createRigidArea(new Dimension(30, 30));

		// Container painel = new JPanel(new FlowLayout());

		painel.add(novaLinha(box, lblMatricula, txtMatricula));
		painel.add(novaLinha(lblNome, txtNome));
		painel.add(novaLinha(lblSerie, txtSerie, lblCurso, txtCurso));

		painel.add(novaLinha(btnAnterior, box, btnProximo));

		this.add(painel);
	}
    private JPanel novaLinha(Component... componentes) {
		return novaLinha(FlowLayout.TRAILING, componentes);
	}

	private JPanel novaLinha(int alinhamento, Component... componentes) {
		// alinhamento= FlowLayout.TRAILING;
		JPanel painel = new JPanel(new FlowLayout(alinhamento, 3, 2));
		for (Component component : componentes) {
			painel.add(component);
		}
		return painel;
	}
    
}
