import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PessoaDAO implements IPessoaDAO {
    public void conferir(){
        String nomeArquivo = "dados.txt";

        System.out.println("Lendo o conteúdo do arquivo usando BufferedReader:\n");

        
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {

            String linha="";
            
            while (reader.readLine()!=null) {
                linha = reader.readLine()+"";
                String campos[] = linha.split(";");
                if(campos[0].equals("1")){
                    Pessoa pessoa = new Pessoa(campos[1], campos[2]);
                    inserir(pessoa);
                }
                if(campos[0].equals("2")){
                    String email = campos[1];
                    excluir(email);
                }
                if(campos[0].equals("3")){
                    Pessoa pessoa = new Pessoa(campos[1], campos[2]);
                    atualizar(pessoa);
                }
            }

        } catch (IOException e) {
            System.err.println("Ocorreu um erro ao ler o arquivo: " + e.getMessage());
            e.printStackTrace();
        }
    }
    @Override
    public void inserir(Pessoa pessoa) {
        
        String sql = "INSERT INTO pessoal(nome, email) VALUES (?, ?)";
        try {
            Connection con = ConexaoBD.obterConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, pessoa.getNome());
            ps.setString(2, pessoa.getEmail());
            ps.executeUpdate();
            fechaConexao(con, ps);

        } catch (Exception e) {
            IPessoaDAO dao = new PessoaDAOCSV();
            dao.inserir(pessoa);

        }
    }

    public void fechaConexao(Connection con, PreparedStatement ps) {
        try {
            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public Pessoa consultarPorEmail(String email) {
        Pessoa pessoa = null;
        String sql = "SELECT * FROM pessoal WHERE email = ?";
        try {
            Connection con = ConexaoBD.obterConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                pessoa = new Pessoa();
                pessoa.setNome(rs.getString("nome"));
                pessoa.setEmail(rs.getString("email"));
            }
            rs.close();
            fechaConexao(con, ps);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return pessoa;
    }

    @Override
    public List<Pessoa> listar() {
        List<Pessoa> lista = new ArrayList<Pessoa>();
        String sql = "SELECT * FROM pessoal";
        try {
            Connection con = ConexaoBD.obterConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Pessoa pessoa = new Pessoa();
                pessoa.setNome(rs.getString("nome"));
                pessoa.setEmail(rs.getString("email"));
                lista.add(pessoa);
            }
            rs.close();
            fechaConexao(con, ps);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public void atualizar(Pessoa pessoa) {
        String sql = "UPDATE pessoal SET nome = ? WHERE email = ?";
        try {
            Connection con = ConexaoBD.obterConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, pessoa.getNome());
            ps.setString(2, pessoa.getEmail());
            ps.executeUpdate();
            fechaConexao(con, ps);
        } catch (Exception e) {
            IPessoaDAO dao = new PessoaDAO();
            dao.atualizar(pessoa);
        }
    }

    @Override
    public void excluir(String email) {
        String sql = "DELETE FROM pessoal WHERE email = ?";
        try {
            Connection con = ConexaoBD.obterConexao();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.executeUpdate();
            fechaConexao(con, ps);
        } catch (Exception e) {
            IPessoaDAO dao = new PessoaDAO();
            dao.excluir(email);
        }
    }
}
