import java.util.Date;
import java.text.SimpleDateFormat;

public class Filme extends Gravacao {
    public String diretor;
    public Date dataDeLancamento;
    public String distribuidor;

    public Filme(int numeroCatalogo, int numeroDeCopias, String titulo, String midia, String diretor,
            Date dataDeLancamento, String distribuidor) {
        super(numeroCatalogo, numeroDeCopias, titulo, midia);
        this.diretor = diretor;
        this.dataDeLancamento = dataDeLancamento;
        this.distribuidor = distribuidor;
    }

    public Filme(String titulo, String midia, String diretor,
            Date dataDeLancamento, String distribuidor) {
        super(titulo, midia);
        this.diretor = diretor;
        this.dataDeLancamento = dataDeLancamento;
        this.distribuidor = distribuidor;
    }

    @Override
    public String toString() {
        return "Filme [numeroCatalogo=" + numeroCatalogo + ", titulo=" + titulo + ", diretor=" + diretor
                + ", numeroDeCopias=" + numeroDeCopias + ", midia=" + midia + ", dataDeLancamento=" + dataDeLancamento
                + ", distribuidor=" + distribuidor + "]";
    }
}
