import java.io.Serializable;
public class Registro implements Serializable {
    private static final long serialVersionUID = 1L;
    public String[] campos;
    public Registro(String[] campos) { this.campos = campos.clone(); }
}
