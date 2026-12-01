import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Produto extends JFrame {
    private int id;
    private String nome;
    // tive que tratar custo e preço como String pois usam , no lugar de . não sendo
    // reconhecido como número
    private String custo;
    private String preco;
    private int quantidade;
    private String tipo;
    private ArrayList<Produto> listaProdutos;
    private JPanel informacoes;
    private JPanel botoes;
    private JTextField[] campos;
    private int indiceAtual = 0;
    private ImageIcon imagemIcon;
    private JLabel fotoLabel;

    public Produto(int id, String nome, String custo, String preco, int quantidade, String tipo) {
        this.id = id;
        this.nome = nome;
        this.custo = custo;
        this.preco = preco;
        this.quantidade = quantidade;
        this.tipo = tipo;

    }

    public Produto() {
        informacoes = new JPanel();
        botoes = new JPanel();
        setLayout(new BorderLayout());
        informacoes.setLayout(new FlowLayout());
        botoes.setLayout(new BorderLayout());
        carregarProdutos("produtos/produtos.csv");
        String[] labels = { "id", "produto", "custo", "preco", "quantidade", "tipo" };
        campos = new JTextField[labels.length];

        for (int i = 0; i < labels.length; i++) {
            informacoes.add(new JLabel("  " + labels[i] + ":"));
            campos[i] = new JTextField(10);
            campos[i].setEditable(false);
            informacoes.add(campos[i]);
        }

        JButton btnAnterior = new JButton("Anterior");
        JButton btnProximo = new JButton("Próximo");

        botoes.add(btnProximo, BorderLayout.NORTH);
        botoes.add(btnAnterior, BorderLayout.SOUTH);
        add(informacoes, BorderLayout.WEST);
        add(botoes, BorderLayout.EAST);
        ActionListener escutador = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == btnAnterior) {

                    if (indiceAtual == 0) {
                        JOptionPane.showMessageDialog(null, "Este é o primeiro registro!");
                    } else {
                        mostrarRegistro(indiceAtual - 1);
                    }
                } else if (e.getSource() == btnProximo) {

                    if (indiceAtual == listaProdutos.size()) {
                        JOptionPane.showMessageDialog(null, "Este é o último registro!");
                    } else {
                        mostrarRegistro(indiceAtual + 1);
                    }
                }
            }
        };

        btnAnterior.addActionListener(escutador);
        btnProximo.addActionListener(escutador);
        mostrarRegistro(indiceAtual);

        informacoes.setVisible(true);

        pack();
        setVisible(true);
        setSize(1500, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

    }

    private void mostrarRegistro(int indice) {

        if (listaProdutos != null && !listaProdutos.isEmpty() && indice >= 0 && indice < listaProdutos.size()) {
            indiceAtual = indice;
            Produto p = listaProdutos.get(indiceAtual);

            // Limpa todos os campos específicos antes de preencher os novos dados
            for (JTextField campo : campos) {
                campo.setText("");
            }

            campos[0].setText(String.valueOf(p.getId()));
            campos[1].setText(String.valueOf(p.getNome()));
            campos[2].setText(String.valueOf(p.getCusto()));
            campos[3].setText(String.valueOf(p.getPreco()));
            campos[4].setText(String.valueOf(p.getQuantidade()));
            campos[5].setText(String.valueOf(p.getTipo()));
            if (p.getTipo().equals("Alimentos")) {
                imagemIcon = new ImageIcon("produtos/Alimentos.png");
            } else if (p.getTipo().equals("Bebidas")) {
                imagemIcon = new ImageIcon("produtos/Bebidas.png");
            } else if (p.getTipo().equals("Brinquedos")) {
                imagemIcon = new ImageIcon("produtos/Brinquedos.png");
            } else if (p.getTipo().equals("Cosméticos")) {
                imagemIcon = new ImageIcon("produtos/Cosmeticos.png");
            } else if (p.getTipo().equals("Eletrônicos")) {
                imagemIcon = new ImageIcon("produtos/Eletronicos.png");
            } else if (p.getTipo().equals("Esportes")) {
                imagemIcon = new ImageIcon("produtos/Esportes.png");
            } else if (p.getTipo().equals("Limpeza")) {
                imagemIcon = new ImageIcon("produtos/Limpeza.png");
            } else if (p.getTipo().equals("Livros")) {
                imagemIcon = new ImageIcon("produtos/Livros.png");
            } else if (p.getTipo().equals("Móveis")) {
                imagemIcon = new ImageIcon("produtos/Moveis.png");
            } else if (p.getTipo().equals("Roupas")) {
                imagemIcon = new ImageIcon("produtos/Roupas.png");
            }
            fotoLabel = new JLabel(imagemIcon);
            add(fotoLabel, BorderLayout.CENTER);

        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCusto() {
        return custo;
    }

    public void setCusto(String custo) {
        this.custo = custo;
    }

    public String getPreco() {
        return preco;
    }

    public void setPreco(String preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return id + ";" + nome + ";" + custo + ";" + preco + ";" + quantidade + ";" + tipo;
    }

    public List<Produto> carregarProdutos(String caminhoArquivo) {
        List<Produto> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            // pular cabeçalho
            br.readLine();

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty())
                    continue;

                String[] dados = linha.split(";", -1);
                id = Integer.parseInt(dados[0].trim());
                nome = dados[1].trim();
                custo = dados[2];
                preco = dados[3];
                quantidade = Integer.parseInt(dados[4].trim());
                tipo = dados[5];

                lista.add(new Produto(id, nome, custo, preco, quantidade, tipo));
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Erro ao ler o arquivo CSV: " + e.getMessage());
        }

        return lista;
    }

    public static void main(String[] args) {
        Produto produtos = new Produto();
    }

}
