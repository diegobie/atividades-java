import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
public class TabelaDAO {
    private static TabelaDAO instancia;
    private final File arquivo;
    private final List<String[]> dados = new ArrayList<>();
    private String cabecalho = "matrícula;nome;email;senha;cargo;turma;setor";
    private TabelaDAO() {
        arquivo = new File("tabela.csv");
        carregar();
    }
    public static synchronized TabelaDAO getInstance() {
        if (instancia == null) instancia = new TabelaDAO();
        return instancia;
    }
    private synchronized void carregar() {
        dados.clear();
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(arquivo), StandardCharsets.UTF_8))) {
            String linha = br.readLine();
            if (linha != null) cabecalho = linha.replaceFirst("^\\uFEFF", "");
            while ((linha = br.readLine()) != null) dados.add(linha.split(";", -1));
        } catch (IOException e) { throw new IllegalStateException("Não foi possível ler tabela.csv: " + e.getMessage(), e); }
    }
    public synchronized boolean autenticar(String matricula, String senha) {
        for (String[] d : dados) if (d.length >= 4 && d[0].equals(matricula) && d[3].equals(senha)) return true;
        return false;
    }
    public synchronized List<Registro> listar() {
        List<Registro> copia = new ArrayList<>();
        for (String[] d : dados) copia.add(new Registro(d));
        return copia;
    }
    public synchronized void atualizar(int i, String[] d) {
        if (i < 0 || i >= dados.size() || d.length != 7) throw new IllegalArgumentException("Registro inválido.");
        dados.set(i, d.clone()); salvar();
    }
    public synchronized void deletar(int i) {
        if (i < 0 || i >= dados.size()) throw new IllegalArgumentException("Registro inválido.");
        dados.remove(i); salvar();
    }
    public synchronized void salvar() {
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(arquivo), StandardCharsets.UTF_8))) {
            bw.write(cabecalho); bw.newLine();
            for (String[] d : dados) { bw.write(String.join(";", d)); bw.newLine(); }
        } catch (IOException e) { throw new IllegalStateException("Não foi possível salvar CSV: " + e.getMessage(), e); }
    }
}
