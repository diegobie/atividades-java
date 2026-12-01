package atv1;
public class CalculadoraDePares {
    public int somar(int x, int y) throws NaoParException{
        testar(x,y);
        int resultado = x+y;
        return resultado;
    }
    public int subtrair(int x, int y) throws NaoParException{
        testar(x,y);
        int resultado = x-y;
        return resultado;
    }
    public int multiplicar(int x, int y) throws NaoParException{
        testar(x,y);
        int resultado = x*y;
        return resultado;
    }
    public int dividir(int x, int y) throws NaoParException{
        testar(x, y);
        int resultado = x/y;
        return resultado;
    }
    public void testar(int x, int y) throws NaoParException{
        if(x%2!=0){
            throw new NaoParException(x);
        }
        if(y%2!=0){
            throw new NaoParException(y);
        }
    }
}
