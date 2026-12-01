package server;


import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

import util.Carro;
import util.iCarro;

public class GerenciadorDeCarros extends UnicastRemoteObject implements iCarro{
     static List<Carro> carros = null;
     private static GerenciadorDeCarros gerenciador;

     private GerenciadorDeCarros() throws RemoteException{
        super();
        carros = carregaDados();
     }
     
     public static GerenciadorDeCarros instancia() throws RemoteException{
        if(gerenciador==null){
            gerenciador = new GerenciadorDeCarros();
        }
        return gerenciador;
     }
     public Carro getCarro(int id){
        carros  = ( carros == null ? carregaDados() : carros );
          
          try {
            for (Carro carroI : carros) {
                if(carroI.getId() == id)
                    return carroI;
            }
          
          } catch (IndexOutOfBoundsException  e) {            
            System.err.println(e.getMessage());
            System.err.println(e.getCause());            
          }
          
          System.err.println("Carro de indice " + id + " não encontrado.");          
        return null;
     }


    private static List<Carro> carregaDados() {

        List<String> linhas = GerenciadorDeArquivo.instancia().getLinhas();
        System.out.println("Total de linhas carregadas :" + linhas.size());

        List<Carro> carros = new ArrayList<>();

        for (String linha : linhas) {
            try { // Tenta quebrar a linha
                String[] dados = linha.split(",", -1);
                int id = Integer.parseInt(dados[0]);
                String modelo = dados[1];
                int ano = Integer.parseInt(dados[2]);
                float quilometragem = Float.parseFloat(dados[3]);
                String cambio = dados[4];

                Carro carro = new Carro(id, modelo, ano, quilometragem, cambio);
                carros.add(carro);

            } catch (Exception erro) {
                System.err.println(erro.getMessage() +
                        " \n" + erro.getCause() +
                        " \n" + linha);
            }
        }

        return carros;
    }

    public static void main(String[] args) {

		try {
            
			
			LocateRegistry.createRegistry(1099);
			Naming.bind("rmi:///GerenciadorDeCarros", GerenciadorDeCarros.instancia());			
			System.out.println("Servidor rodando!");
		} catch (Exception e) {
			e.printStackTrace();
		}		
    }

    @Override
    public Carro recebeCarro(int id) throws RemoteException {
        
        for (Carro carro : carros) {
            if (carro.getId()==id) {
                return carro;
            }
        }
        return null;
    }

    @Override
    public void salvarCarro(String id, String modelo, String ano, String quilometragem, String cambio) throws RemoteException {
        GerenciadorDeArquivo.instancia().adicionarLinhaESalvar(id+","+modelo+","+ano+","+quilometragem+","+cambio);
    }
}
