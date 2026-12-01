package atv2;

public class MyClass {
    public static void main(String[] args) throws ContaExcecao{
        Conta minhaConta = new Conta();
        minhaConta.deposita(0001);
        //minhaConta.setLimite(100);
        minhaConta.saca(1000);

        System.out.println("Seu saldo é de: "+minhaConta.mostrarSaldo());
        
    }
}
