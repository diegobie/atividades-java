import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.*;
;

public class Principal {
    private ArrayList<Midia> listaF;
    private ArrayList<Midia> listaS;
    private ArrayList<Midia> listaD;
    private ArrayList<Midia> listaErrada;
    private int i;
    private String[] temas;
    Scanner sc = new Scanner("midias.csv");

    public Principal() {
        this.listaF = new ArrayList<>();
        this.listaS = new ArrayList<>();
        this.listaD = new ArrayList<>();
        this.listaErrada= new ArrayList<>();
        i=0;
        temas = new String[32];
        
    }
    //2-a)
    public void carregaDados(){
        String caminhoArquivo = "midias.csv";
        try (BufferedReader br = new BufferedReader(new FileReader(caminhoArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(",", -1);
                
                int id = Integer.parseInt(dados[0]);
                double duracao = Double.parseDouble(dados[1]);
                double avaliacao = Double.parseDouble(dados[2]);
                double bilheteria = Double.parseDouble(dados[3]);
                int numeroTemporadas = Integer.parseInt(dados[4]);
                int episodiosPorTemp = Integer.parseInt(dados[5]);
                String tema = dados[6];
                temas[i] = dados[6];

                

            
                if (bilheteria > 0.0f) {
                    listaF.add(new Filme( bilheteria, id, duracao, avaliacao));
                } else if (numeroTemporadas > 0.0f || episodiosPorTemp> 0.0f) {
                    listaS.add(new Serie(episodiosPorTemp, numeroTemporadas, id, duracao, avaliacao));
                } else if(tema!=" "){
                    listaD.add(new Documentario(tema, id, duracao, avaliacao));
                } else {
                    //listaErrada.add()
                }
                i++;
            }
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }
    //2-b)
    public void salvaFalhas(){
        try {
            FileOutputStream out = new FileOutputStream("midias.csv");
            PrintStream ps = new PrintStream(out);

            
        } catch (Exception e) {
            // TODO: handle exception
        }
            
        
    }

    //3-a)
    public void mostraTemas(){
        for(int i=0; i<temas.length; i++){
            System.out.println(temas[i]);
        }
    }
    public void mostraSucessos(){
        
    }
    public static void main(String[] args) {
        Principal principal = new Principal();
        principal.carregaDados();
        principal.mostraTemas();
    }
}

