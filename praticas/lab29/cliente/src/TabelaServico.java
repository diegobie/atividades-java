import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
public interface TabelaServico extends Remote {
    String login(String matricula, String senha) throws RemoteException;
    List<Registro> listar(String token) throws RemoteException;
    void atualizar(String token, int indice, String[] campos) throws RemoteException;
    void deletar(String token, int indice) throws RemoteException;
    void salvar(String token) throws RemoteException;
}
