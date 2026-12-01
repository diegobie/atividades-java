package atv2;

public class ContaExcecao extends Exception{
    public ContaExcecao(){
        toString();
    }
    @Override
    public String toString() {
        return "Saldo negativo";
    }
}
