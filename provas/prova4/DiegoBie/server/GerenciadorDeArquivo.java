package server;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorDeArquivo {
    private static GerenciadorDeArquivo gerenciador;
    private List<String> linhas;
    
    private String nomeDoArquivo;
    
    /** Inicializa o gerenciador e carrega cada linha em um ArrayList */
    private GerenciadorDeArquivo(String nomeArquivo) {
        this.linhas = new ArrayList<String>();        
        this.nomeDoArquivo = nomeArquivo;
        abrirArquivo() ;
    }
    public static GerenciadorDeArquivo instancia(){
        if(gerenciador==null){
            gerenciador=new GerenciadorDeArquivo("server/carros.csv");
        }
        return gerenciador;
    }
    /** Fun��o para abrir um arquivo de texto e armazenar cada linha em um ArrayList*/
    private void abrirArquivo() {    	
    	linhas.clear();    	
    	
        try (BufferedReader br = new BufferedReader(new FileReader(nomeDoArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                linhas.add(linha);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Fun��o para salvar o ArrayList no arquivo, substituindo o conte�do existente*/
    public void salvarArquivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeDoArquivo))) {
            for (String linha : linhas) {
                bw.write(linha);
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Fun��o para adicionar uma linha ao ArrayList e salvar no arquivo*/
    public void adicionarLinhaESalvar(String linha) {
        linhas.add(linha);
        salvarArquivo();
    }


    // Getter para obter o ArrayList
    public List<String> getLinhas() {
        return linhas;
    }

    public void mostraLinhas() {
        for (String string : linhas) {
			System.out.println(string);
		}
    }
    
    public  void limparArquivo() {
    	linhas.clear();
    	salvarArquivo();
    }
    
}