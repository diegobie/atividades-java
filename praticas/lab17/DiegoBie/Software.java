public class Software extends Gravacao{
    public int versao;
    public String plataforma;
    @Override
    public String toString() {
        return "Software [numeroCatalogo=" + numeroCatalogo + ", versao=" + versao + ", titulo=" + titulo
                + ", numeroDeCopias=" + numeroDeCopias + ", plataforma=" + plataforma + ", midia=" + midia + "]";
    }
    public Software(int numeroCatalogo, int numeroDeCopias, String titulo, String midia, int versao,
            String plataforma) {
        super(numeroCatalogo, numeroDeCopias, titulo, midia);
        this.versao = versao;
        this.plataforma = plataforma;
    }
    public Software(String titulo, String midia, int versao,
            String plataforma) {
        super(titulo, midia);
        this.versao = versao;
        this.plataforma = plataforma;
    }

    
}
