package atv1;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws NaoParException{
        int res =0;
        CalculadoraDePares calculadora = new CalculadoraDePares();
        Scanner sc = new Scanner(System.in);
        System.out.println("digite o primeiro numero: ");
        int x= sc.nextInt();
        System.out.println("digite o segundo numero: ");
        int y= sc.nextInt();
        res = calculadora.dividir(x,y);
        System.out.println("Resposta = "+ res);
        sc.close();

    }
}
