import java.awt.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import javax.swing.*;
public class TabelaGUI extends JFrame {
    private static final long serialVersionUID = 1L;
    private TabelaServico servico;
    private String token;
    private List<Registro> dados;
    private int index = 0;
    private final JTextField[] campos = new JTextField[7];
    private final String[] rotulos = {"Matrícula", "Nome", "Email", "Senha", "Cargo", "Turma", "Setor"};
    public TabelaGUI() throws Exception {
        setTitle("Tabela - Cliente RMI"); setSize(620, 430);
        setDefaultCloseOperation(EXIT_ON_CLOSE); setLocationRelativeTo(null);
        Registry registry = LocateRegistry.getRegistry(argsHost());
        servico = (TabelaServico) registry.lookup("TabelaServico");
        autenticar();
        dados = servico.listar(token);
        setLayout(new FlowLayout(FlowLayout.LEFT));
        for (int i=0;i<campos.length;i++) {
            add(new JLabel(rotulos[i] + ":"));
            campos[i] = new JTextField(42);
            if (i == 3) campos[i].setEditable(false); // senha nunca é exibida nem editada
            add(campos[i]);
        }
        JButton anterior = new JButton("Anterior"), proximo = new JButton("Próximo");
        JButton atualizar = new JButton("Atualizar"), deletar = new JButton("Deletar"), salvar = new JButton("Salvar");
        anterior.addActionListener(e -> navegar(-1)); proximo.addActionListener(e -> navegar(1));
        atualizar.addActionListener(e -> atualizar()); deletar.addActionListener(e -> deletar()); salvar.addActionListener(e -> salvar());
        add(anterior); add(proximo); add(atualizar); add(deletar); add(salvar);
        mostrar();
    }
    private String argsHost() { String h = System.getProperty("servidor.rmi"); return h == null || h.isBlank() ? "localhost" : h; }
    private void autenticar() throws Exception {
        while (true) {
            JTextField matricula = new JTextField();
            JPasswordField senha = new JPasswordField();
            Object[] msg = {"Matrícula:", matricula, "Senha:", senha};
            int op = JOptionPane.showConfirmDialog(this, msg, "Autenticação obrigatória", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
            if (op != JOptionPane.OK_OPTION) throw new Exception("Login cancelado.");
            try { token = servico.login(matricula.getText(), new String(senha.getPassword())); return; }
            catch (Exception ex) { JOptionPane.showMessageDialog(this, "Matrícula ou senha incorreta.", "Acesso negado", JOptionPane.ERROR_MESSAGE); }
        }
    }
    private void mostrar() {
        if (dados == null || dados.isEmpty()) { for (JTextField c: campos) c.setText(""); return; }
        String[] d = dados.get(index).campos;
        for (int i=0;i<campos.length;i++) campos[i].setText(i < d.length ? d[i] : "");
        campos[3].setText("********"); // não revelar senha armazenada
    }
    private void recarregar() throws Exception { dados = servico.listar(token); if (dados.isEmpty()) index=0; else index=Math.min(index,dados.size()-1); mostrar(); }
    private void navegar(int delta) { if (!dados.isEmpty()) { index=Math.max(0,Math.min(dados.size()-1,index+delta)); mostrar(); } }
    private void atualizar() {
        if (dados.isEmpty()) return;
        String[] d = new String[7];
        for (int i=0;i<7;i++) d[i]=campos[i].getText();
        d[3]=dados.get(index).campos[3]; // preservar senha real, nunca a máscara
        try { servico.atualizar(token,index,d); recarregar(); JOptionPane.showMessageDialog(this,"Registro atualizado."); }
        catch (Exception e) { erro(e); }
    }
    private void deletar() {
        if (dados.isEmpty()) return;
        if (JOptionPane.showConfirmDialog(this,"Deletar este registro?","Confirmar",JOptionPane.YES_NO_OPTION)!=JOptionPane.YES_OPTION) return;
        try { servico.deletar(token,index); recarregar(); }
        catch (Exception e) { erro(e); }
    }
    private void salvar() { try { servico.salvar(token); JOptionPane.showMessageDialog(this,"Dados salvos no servidor."); } catch(Exception e) { erro(e); } }
    private void erro(Exception e) { JOptionPane.showMessageDialog(this,e.getMessage(),"Erro",JOptionPane.ERROR_MESSAGE); }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { try { new TabelaGUI().setVisible(true); } catch(Exception e) { JOptionPane.showMessageDialog(null,"Não foi possível conectar/autenticar: "+e.getMessage()); } });
    }
}
