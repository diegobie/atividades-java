package util;

import java.rmi.Remote;
import java.rmi.RemoteException;


public interface iCarro extends Remote{
    public Carro recebeCarro(int id) throws RemoteException;
    public void salvarCarro(String id, String modelo, String ano, String quilometragem, String cambio) throws RemoteException;
}