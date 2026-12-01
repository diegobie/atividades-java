import java.io.*;
import java.util.*;

public class PesquisaArquivo {
    public static void main(String[] args) throws FileNotFoundException {
        
        String nome = args[0];
        File arquivo = new File(nome);
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> linhas = new ArrayList<>();
        System.out.print("Qual palavra você quer buscar? ");
        String palavra = sc.nextLine();
        Scanner ler = new Scanner(arquivo);
        int cont = 1;
        while (ler.hasNextLine()) {
            String linhaAtual = ler.nextLine();
            if (linhaAtual.contains(palavra)) {
                linhas.add(cont);
            }
            cont++;
        }
        if (linhas.isEmpty()) {
            System.out.println("palavra nao foi achada");
        } else {
            String listaFormatada = linhas.toString().replace("[", "").replace("]", "");
            System.out.println(palavra + " aparece nas linhas: " + listaFormatada);
        }
    }
}
