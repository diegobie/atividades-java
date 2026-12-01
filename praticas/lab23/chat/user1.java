package chat;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Scanner;

public class user1 extends UnicastRemoteObject implements iCliente {

    public user1() throws RemoteException {
    }

    @Override
    public void receberMensagem(String msg) throws RemoteException {
        System.out.println("\nServidor: " + msg);
        System.out.print("Você: ");
    }

    public static void main(String args[]) throws Exception {

        user1 cliente = new user1();
        iChat remoteCal = (iChat) Naming.lookup("rmi:///server1");

    
        remoteCal.registrar(cliente);

        Scanner sc = new Scanner(System.in);
        System.out.println("Chat iniciado! Digite '!exit' para encerrar.");

        while (true) {
            System.out.print("Você: ");
            String t1 = sc.nextLine();

            if (t1.equalsIgnoreCase("!exit")) {
                System.out.println("Chat encerrado.");
                break;
            }

            remoteCal.MandarMensagem(t1);
        }

        sc.close();
        System.exit(0);
    }
}
