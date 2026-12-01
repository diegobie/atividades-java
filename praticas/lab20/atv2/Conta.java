package atv2;

public class Conta {
    private int saldo=0;
    public void deposita(int valor){
        saldo+=valor;
    }
    public void saca(int valor) throws ContaExcecao{
        if(saldo<valor){
            throw new ContaExcecao();
        }else{
            saldo-=valor;;
        }
    }
    public int mostrarSaldo(){
        return saldo;
    }
}
