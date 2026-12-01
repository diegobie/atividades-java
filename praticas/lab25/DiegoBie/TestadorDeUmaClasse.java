class UmaClasse {
    static int contador = 0;
    public static UmaClasse instanciaUnica;

    private UmaClasse(){
        contador++;
    }
    public static int getContador(){
        return contador;
    }
    public static UmaClasse instancia(){
        if(instanciaUnica==null){
            instanciaUnica = new UmaClasse();
        }
        return instanciaUnica;
    }
}
public class TestadorDeUmaClasse{
    public static void main(String[] args) {
        
        for (int i = 0; i < 4; i++) {
            UmaClasse.instancia();
        }
        System.out.println("Total de instâncias criadas = "+UmaClasse.getContador());
    }
}
