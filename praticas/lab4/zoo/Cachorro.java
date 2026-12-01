package zoo;

public class Cachorro extends Mamifero {
    private int numeroRegistro=0;
    public Cachorro(){

    }
    public Cachorro(String novoNome){
        nome=novoNome;
    }
    public void reclamar(){

    }
    public int getNumeroRegistro() {
        return numeroRegistro;
    }
    public void setNumeroRegistro(int numeroRegistro) {
        this.numeroRegistro = numeroRegistro;
    }
    @Override
    public void emitirSom() {
        System.out.println("Au au au");
    }
}
