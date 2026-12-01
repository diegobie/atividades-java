package atv1;
public class NaoParException extends Exception{
    private int excecao;
    public NaoParException(int valor){
        excecao = valor;
    }
    @Override
    public String toString() {
        return "O número "+excecao+" não é par";
    }
}
