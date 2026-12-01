public class Publicacao extends Biblioteca{
    private String titulo;
    private String editor;
    @Override
    public String toString() {
        return "Publicacao [numeroCatalogo=" + numeroCatalogo + ", titulo=" + titulo + ", numeroDeCopias="
                + numeroDeCopias + ", editor=" + editor + "]";
    }
    public Publicacao(int numeroCatalogo, int numeroDeCopias, String titulo, String editor) {
        super(numeroCatalogo, numeroDeCopias);
        this.titulo = titulo;
        this.editor = editor;
    }

    
}
