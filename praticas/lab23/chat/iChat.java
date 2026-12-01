package chat;
import java.rmi.*;

public interface iChat extends Remote {
    
    public void registrar(iCliente cliente) throws RemoteException;
    public void MandarMensagem(String msg) throws RemoteException;
}
