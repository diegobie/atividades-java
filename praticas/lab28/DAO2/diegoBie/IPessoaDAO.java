import java.util.List;

public interface IPessoaDAO {

    public void inserir(Pessoa pessoa);

    public Pessoa consultarPorEmail(String email);

    public List<Pessoa> listar();

    public void atualizar(Pessoa pessoa);

    public void excluir(String email);

    public void conferir();
}
