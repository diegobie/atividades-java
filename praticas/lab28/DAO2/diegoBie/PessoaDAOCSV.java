import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class PessoaDAOCSV implements IPessoaDAO{
    @Override
    public void excluir(String email) {
        String linha = "2"+";"+email;
        escrever(linha);
    }
    @Override
    public void inserir(Pessoa pessoa) {
        String linha = "1"+";"+pessoa.getNome()+";"+pessoa.getEmail();
        escrever(linha);
    }
    @Override
    public Pessoa consultarPorEmail(String email) {
        return null;
        
    }
    @Override
    public List<Pessoa> listar() {
        return null;
        
    }
    @Override
    public void atualizar(Pessoa pessoa) {
        String linha = "3"+";"+pessoa.getNome()+";"+pessoa.getEmail();
        escrever(linha);
    }
    public void escrever(String linha){
        String nomeArquivo = "dados.txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeArquivo))) {
                
                writer.write(linha);
                writer.newLine(); // Adiciona uma quebra de linha compatível com o sistema operacional

                System.out.println("Arquivo gravado com sucesso usando BufferedWriter!");

            } catch (IOException e1) {
                System.err.println("Ocorreu um erro ao escrever no arquivo: " + e1.getMessage());
                e1.printStackTrace();
            }
    }
    @Override
    public void conferir() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'conferir'");
    }
}
