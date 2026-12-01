public class Filme extends Midia {
    private double bilheteria;

    public Filme(double bilheteria, int id, double duracao, double avaliacao) {
        super(id, duracao, avaliacao);
        this.bilheteria = bilheteria;
    }

    public boolean ehSucesso(){
        if(bilheteria>50 && this.getAvaliacao()>=7){
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Filme{");
        sb.append("id=").append(getId());
        sb.append(", duracao=").append(getDuracao());
        sb.append(", avaliacao=").append(getAvaliacao());
        sb.append("bilheteria=").append(bilheteria);
        sb.append('}');
        return sb.toString();
    }

}
