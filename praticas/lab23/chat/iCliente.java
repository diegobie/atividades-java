package chat;
import java.rmi.*;

public interface iCliente extends Remote {
    public void receberMensagem(String msg) throws RemoteException;
}
