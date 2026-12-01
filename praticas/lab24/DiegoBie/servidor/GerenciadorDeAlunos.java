package servidor;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.util.ArrayList;
import java.util.List;

import chat.server1;
import util.iCliente;

public class GerenciadorDeAlunos implements iCliente{
     static List<Aluno> alunos = null;

     public GerenciadorDeAlunos() throws RemoteException{
        alunos = carregaDados();
     }
  
     public static Aluno getAluno(int id){
        alunos  = ( alunos == null ? carregaDados() : alunos );
          
          try {
            for (Aluno alunoI : alunos) {
                if(alunoI.getId() == id)
                    return alunoI;
            }
          
          } catch (IndexOutOfBoundsException  e) {            
            System.err.println(e.getMessage());
            System.err.println(e.getCause());            
          }
          
          System.err.println("Aluno de indice " + id + " não encontrado.");          
        return null;
     }


    private static List<Aluno> carregaDados() {

        GerenciadorDeArquivo arquivos = new GerenciadorDeArquivo("servidor/alunos.csv");
        List<String> linhas = arquivos.getLinhas();
        System.out.println("Total de linhas carregadas :" + linhas.size());

        List<Aluno> alunos = new ArrayList<>();

        for (String linha : linhas) {
            try { // Tenta quebrar a linha
                String[] dados = linha.split(",", -1);
                int id = Integer.parseInt(dados[0]);
                String nome = dados[1];
                String email = dados[2];
                char genero = dados[3].charAt(0);
                String turma = dados[4];

                Aluno aluno = new Aluno(id, nome, email, turma, genero);
                alunos.add(aluno);

            } catch (Exception erro) {
                System.err.println(erro.getMessage() +
                        " \n" + erro.getCause() +
                        " \n" + linha);
            }
        }

        return alunos;
    }

    

    public int recebeAluno(Aluno aluno) {
        return aluno.getId();
    }

    public static void main(String args[]) {
        try {
            server1 srv = new server1();
            LocateRegistry.createRegistry(1099);
            Naming.bind("rmi:///GerenciadorDeAlunos", srv);
            System.out.println("Servidor rodando!");
            GerenciadorDeAlunos gerenciadorDeAlunos = new GerenciadorDeAlunos();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
