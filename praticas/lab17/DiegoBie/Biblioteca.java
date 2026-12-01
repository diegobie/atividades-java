public abstract class Biblioteca {
    protected  int numeroCatalogo;
    protected int numeroDeCopias;

    public Biblioteca(int numeroCatalogo, int numeroDeCopias) {
        this.numeroCatalogo = numeroCatalogo;
        this.numeroDeCopias = numeroDeCopias;
    }
    public Biblioteca(){
        
    }
    public void Adquirir(){

    }
    public void retornar(){

    }
    @Override
    public String toString() {
        return "Biblioteca [numeroCatalogo=" + numeroCatalogo + ", numeroDeCopias=" + numeroDeCopias + "]";
    }

}
