public class Gravacao extends Biblioteca {
    protected String titulo;
    protected String midia;
    
    public Gravacao(int numeroCatalogo, int numeroDeCopias, String titulo, String midia) {
        super(numeroCatalogo, numeroDeCopias);
        this.titulo = titulo;
        this.midia = midia;
    }
    public Gravacao(String titulo, String midia) {
        this.titulo = titulo;
        this.midia = midia;
    }
    @Override
    public String toString() {
        return "Gravacao [numeroCatalogo=" + numeroCatalogo + ", titulo=" + titulo + ", numeroDeCopias="
                + numeroDeCopias + ", midia=" + midia + "]";
    }

    
}
