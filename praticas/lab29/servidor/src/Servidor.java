import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
public class Servidor {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            Registry registro = LocateRegistry.getRegistry();
            registro.rebind("TabelaServico", new TabelaProxy());
            System.out.println("Servidor RMI pronto. CSV: " + new java.io.File("tabela.csv").getAbsolutePath());
        } catch (Exception e) { e.printStackTrace(); }
    }
}
