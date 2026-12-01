// import java.io.File;
// import java.util.Scanner;
// import java.io.BufferedReader;

// public class SubstituiPalavra {
//     public static void main(String[] args) {
//         String nome = args[0];
//         File arquivo = new File(nome);
//         Scanner busca = new Scanner(System.in);
//         Scanner substitui = new Scanner(System.in);
//         System.out.print("Qual palavra você quer buscar? ");
//         String palavraB = busca.nextLine();
//         System.out.println("Por qual vc quer substituir? ");
//         String palavraS = substitui.nextLine();
//         BufferedReader ler = new BufferedReader(arquivo);
        
//         while (ler!=null) {
//             String linhaAtual = ler.readLine();
//             if (linhaAtual.contains(palavraB)) {
//                 linhaAtual.replace("palavraB", "palavraS");
//             }
//         }

//     }
// }
import java.io.*;
import java.util.Scanner;

public class SubstituiPalavra {
    public static void main(String[] args) throws IOException {

        String nome = args[0];
        File arquivo = new File(nome);

        Scanner entrada = new Scanner(System.in);

        System.out.print("Qual palavra você quer buscar? ");
        String palavraB = entrada.nextLine();

        System.out.print("Por qual você quer substituir? ");
        String palavraS = entrada.nextLine();

        BufferedReader ler = new BufferedReader(new FileReader(arquivo));
        StringBuilder conteudo = new StringBuilder();

        String linhaAtual;

        while ((linhaAtual = ler.readLine()) != null) {
            linhaAtual = linhaAtual.replace(palavraB, palavraS);
            conteudo.append(linhaAtual).append("\n");
        }

        ler.close();

        BufferedWriter escrever = new BufferedWriter(new FileWriter(arquivo));
        escrever.write(conteudo.toString());
        escrever.close();

        System.out.println("Substituição realizada com sucesso!");
    }
}