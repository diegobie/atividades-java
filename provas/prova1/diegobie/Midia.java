public abstract class Midia {
    private int id;
    private double duracao;
    private double avaliacao;
    public Midia(int id, double duracao, double avaliacao) {
        this.id = id;
        this.duracao = duracao;
        this.avaliacao = avaliacao;
    }

    public double getAvaliacao() {
        return avaliacao;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Midia{");
        sb.append("id=").append(id);
        sb.append(", duracao=").append(duracao);
        sb.append(", avaliacao=").append(avaliacao);
        sb.append('}');
        return sb.toString();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }

    public void setAvaliacao(double avaliacao) {
        this.avaliacao = avaliacao;
    }
    
    

    
}
