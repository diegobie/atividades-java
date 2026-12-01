package user;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.Naming;
import java.rmi.RemoteException;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import util.Carro;
import util.iCarro;

public class Janela extends JFrame {
    iCarro remoteCal;
    String campos[];
    JLabel lblId, lblModelo, lblAno, lblQuilometragem, lblCambio;
    JTextField txtId, txtModelo, txtAno, txtQuilometragem, txtCambio;
    JButton btnProximo, btnAnterior, btnSalvar, btnNovo;
    int id = 1;

    public Janela() {
        try {
            remoteCal = (iCarro) Naming.lookup("rmi:///GerenciadorDeCarros");
        } catch (Exception e) {
            e.printStackTrace();
        }
        setLayout(new BorderLayout());

        add(criaPainelTextfields(), BorderLayout.CENTER);
        add(criaPainelBotoes(), BorderLayout.SOUTH);

        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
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

        lblModelo = new JLabel("Modelo:");
        painel.add(lblModelo);
        txtModelo = new JTextField(20);

        painel.add(txtModelo);

        lblAno = new JLabel("Ano:");
        painel.add(lblAno);
        txtAno = new JTextField(20);

        painel.add(txtAno);

        lblQuilometragem = new JLabel("Quilometragem:");
        painel.add(lblQuilometragem);
        txtQuilometragem = new JTextField(20);

        painel.add(txtQuilometragem);

        lblCambio = new JLabel("Cambio:");
        painel.add(lblCambio);
        txtCambio = new JTextField(20);

        painel.add(txtCambio);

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

        btnNovo = new JButton("Novo");
        btnNovo.addActionListener(escutador);
        btnNovo.setAlignmentX(Component.LEFT_ALIGNMENT);
        painel.add(btnNovo);

        btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(escutador);
        btnSalvar.setAlignmentX(Component.RIGHT_ALIGNMENT);

        painel.add(btnSalvar);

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
                    atualizaDadosNaTela();

                } else if (e.getSource() == btnProximo) {
                    id++;

                    atualizaDadosNaTela();
                } else if (e.getSource() == btnSalvar) {
                    int idAtual = Integer.parseInt(txtId.getText());
                    if (idAtual <= id) {
                        JOptionPane.showMessageDialog(btnSalvar, "Não é possível cadastrar um carro com esse ID");
                    } else {
                        try {
                            remoteCal.salvarCarro(txtId.getText(), txtModelo.getText(), txtAno.getText(),
                                    txtQuilometragem.getText(), txtCambio.getText());
                            JOptionPane.showMessageDialog(btnAnterior, "Carro cadastrado com sucesso", "Ação Concluída",
                                    id);
                        } catch (RemoteException e1) {
                            e1.printStackTrace();
                        }
                        atualizaDadosNaTela();
                    }

                } else if (e.getSource() == btnNovo) {

                    atualizaNovo();

                }

            }
        };
    }

    private void atualizaNovo() {
        id++;
        txtId.setText(id+"");
        txtModelo.setText("");
        txtAno.setText("");
        txtQuilometragem.setText("");
        txtCambio.setText("");

    }

    private void atualizaDadosNaTela() {
        try {
            Carro carro = remoteCal.recebeCarro(id);
            if (carro != null) {
                txtId.setText(carro.getId() + "");
                txtModelo.setText(carro.getModelo());
                txtAno.setText(carro.getAno() + "");
                txtQuilometragem.setText(carro.getQuilometragem() + "");
                txtCambio.setText(carro.getCambio());
            } else {
                limpaDadosNaTela();
                JOptionPane.showMessageDialog(this, "Carro com id não encotrado: " + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private void limpaDadosNaTela() {
        txtId.setText("");
        txtModelo.setText("");
        txtAno.setText("");
        txtQuilometragem.setText("");
        txtCambio.setText("");
    }

    public static void main(String[] args) {

        new Janela();

    }

}
