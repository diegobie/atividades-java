import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.UUID;
/** Proxy remoto: autentica e exige token válido em todas as operações protegidas. */
public class TabelaProxy extends UnicastRemoteObject implements TabelaServico {
    private static final long serialVersionUID = 1L;
    private final TabelaDAO dao = TabelaDAO.getInstance();
    private final Set<String> sessoes = ConcurrentHashMap.newKeySet();
    public TabelaProxy() throws RemoteException { super(); }
    @Override public String login(String matricula, String senha) throws RemoteException {
        if (matricula == null || senha == null || !dao.autenticar(matricula.trim(), senha))
            throw new RemoteException("Matrícula ou senha incorreta.");
        String token = UUID.randomUUID().toString();
        sessoes.add(token);
        return token;
    }
    private void verificar(String token) throws RemoteException {
        if (token == null || !sessoes.contains(token)) throw new RemoteException("Acesso negado. Faça login novamente.");
    }
    @Override public List<Registro> listar(String token) throws RemoteException { verificar(token); return dao.listar(); }
    @Override public void atualizar(String token, int i, String[] campos) throws RemoteException { verificar(token); dao.atualizar(i, campos); }
    @Override public void deletar(String token, int i) throws RemoteException { verificar(token); dao.deletar(i); }
    @Override public void salvar(String token) throws RemoteException { verificar(token); dao.salvar(); }
}
