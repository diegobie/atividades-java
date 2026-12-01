package cliente;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;


import servidor.Aluno;
import servidor.GerenciadorDeAlunos;
import util.iAluno;
import util.iCliente;

public class Janela extends JFrame implements iAluno{

    String campos[];// = {"id","nome","email","genero","turma"};
    JLabel lblId, lblNome, lblEmail, lblGenero, lblTurma;
    JTextField txtId, txtNome, txtEmail, txtGenero, txtTurma;
    JButton btnProximo, btnAnterior;
    int id = 1;

    public Janela() throws RemoteException, MalformedURLException, NotBoundException {
        setLayout(new BorderLayout());

        add(criaPainelTextfields(), BorderLayout.CENTER);
        add(criaPainelBotoes(), BorderLayout.SOUTH);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();

        atualizaDadosNaTela();
    }

    JPanel criaPainelTextfields() {
        JPanel painel = new JPanel();
        painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));
        painel.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));

        lblId = new JLabel("id:");
        painel.add(lblId);
        txtId = new JTextField(20);
        painel.add(txtId);

        lblNome = new JLabel("Nome:");
        painel.add(lblNome);
        txtNome = new JTextField(20);
        painel.add(txtNome);

        lblEmail = new JLabel("Email:");
        painel.add(lblEmail);
        txtEmail = new JTextField(20);
        painel.add(txtEmail);

        lblGenero = new JLabel("Genero:");
        painel.add(lblGenero);
        txtGenero = new JTextField(20);
        painel.add(txtGenero);

        lblTurma = new JLabel("Turma:");
        painel.add(lblTurma);
        txtTurma = new JTextField(20);
        painel.add(txtTurma);

        // painel.setSize(340, 300);
        return painel;
    }

    JPanel criaPainelBotoes() {
        JPanel painel = new JPanel();
        painel.setLayout(new FlowLayout(FlowLayout.CENTER));
        ActionListener escutador = criarEscutadorBotoes();
        painel.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));

        btnAnterior = new JButton("<<<");
        btnAnterior.addActionListener(escutador);
        btnAnterior.setAlignmentX(Component.LEFT_ALIGNMENT);
        painel.add(btnAnterior);

        btnProximo = new JButton(">>>");
        btnProximo.addActionListener(escutador);
        btnProximo.setAlignmentX(Component.RIGHT_ALIGNMENT);
        painel.add(btnProximo);

        // painel.setSize(800, 300);
        return painel;
    }

    ActionListener criarEscutadorBotoes() {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == btnAnterior) {
                    id--;

                } else {
                    id++;
                }
                try {
                    atualizaDadosNaTela();
                } catch (RemoteException e1) {
                    e1.printStackTrace();
                } catch (MalformedURLException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                } catch (NotBoundException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
            }
        };
    }

    private void atualizaDadosNaTela() throws RemoteException, MalformedURLException, NotBoundException {
        iAluno remoteCal = (iAluno) Naming.lookup("rmi:///GerenciadorDeAlunos");
        Aluno aluno = remoteCal.getAlunoPorId(id);
        if (aluno != null) {
            txtId.setText(aluno.getId() + "");
            txtNome.setText(aluno.getNome());
            txtEmail.setText(aluno.getEmail());
            txtGenero.setText(aluno.getGenero() + "");
            txtTurma.setText(aluno.getTurma());
        } else {
            limpaDadosNaTela();
            JOptionPane.showMessageDialog(this, "Aluno com id não encotrado: " + id);
        }
    }

    private void limpaDadosNaTela() {
        txtId.setText("");
        txtNome.setText("");
        txtEmail.setText("");
        txtGenero.setText("");
        txtTurma.setText("");
    }

    public static void main(String[] args) throws RemoteException, MalformedURLException, NotBoundException {

        new Janela();

    }

    @Override
    public Aluno getAlunoPorId(int id) throws RemoteException{
        return GerenciadorDeAlunos.getAluno(id);
    }

    

}
