

import java.io.File;
import java.util. Scanner;

public class GerenciadorDeContas {
private Conta[] pessoas;
private int i=0;

    public void carregaDados(){
        try{
        File arquivo = new File("contas.csv");
        Scanner sc = new Scanner(arquivo);
        sc.nextLine();
        while(sc.hasNextLine()){
            sc.nextLine().split(",");
            pessoas[i].id=sc.nextInt();
            pessoas[i].nome=sc.next();
            pessoas[i].saldo=sc.nextFloat();
            // pessoas[i].limite=sc.nextFloat();
            // pessoas[i].rendimento=sc.nextFloat();

            i++;
        }
        } catch(Exception e){
            System.out.println("não foi possível ler o arquivo");
        }
    }
    
    
    // sc.nextLine
    // nextl
    // whi
    

}
