package chat;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Scanner;

public class server1 extends UnicastRemoteObject implements iChat {


    private iCliente clienteConectado;

    public server1() throws RemoteException {
    }

    public static void main(String args[]) {
        try {
            server1 srv = new server1();
            LocateRegistry.createRegistry(1099);
            Naming.bind("rmi:///server1", srv);
            System.out.println("Servidor rodando!");

            Scanner sc = new Scanner(System.in);
            while (true) {
                String msg = sc.nextLine();

                if (srv.clienteConectado == null) {
                    System.out.println("Nenhum cliente conectado ainda.");
                    continue;
                }

                if (msg.equalsIgnoreCase("!exit")) {
                    System.out.println("Servidor encerrado.");
                    System.exit(0);
                }

                srv.clienteConectado.receberMensagem(msg);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void registrar(iCliente cliente) throws RemoteException {
        this.clienteConectado = cliente;
        System.out.println("Cliente conectado! Digite mensagens para enviar a ele.");
    }

    @Override
    public void MandarMensagem(String msg) throws RemoteException {
        System.out.println("Cliente: " + msg);
    }
}
