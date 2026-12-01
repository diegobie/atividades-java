public class Documentario extends Midia{
    private String tema;

    public Documentario(String tema, int id, double duracao, double avaliacao) {
        super(id, duracao, avaliacao);
        this.tema = tema;
    }
    
    public boolean recomendado(){
        if(this.getAvaliacao()>=8){
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Documentario{");
        sb.append("id=").append(getId());
        sb.append(", duracao=").append(getDuracao());
        sb.append(", avaliacao=").append(getAvaliacao());
        sb.append("tema=").append(tema);
        sb.append('}');
        return sb.toString();
    }

}
