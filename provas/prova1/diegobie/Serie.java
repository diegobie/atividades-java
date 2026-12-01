public class Serie extends Midia {
    private int numeroTemporadas;
    private int episodiosPorTemp;

    public Serie(int episodiosPorTemp, int numeroTemporadas, int id, double duracao, double avaliacao) {
        super(id, duracao, avaliacao);
        this.episodiosPorTemp = episodiosPorTemp;
        this.numeroTemporadas = numeroTemporadas;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Serie{");
        sb.append("id=").append(getId());
        sb.append(", duracao=").append(getDuracao());
        sb.append(", avaliacao=").append(getAvaliacao());
        sb.append("numeroTemporadas=").append(numeroTemporadas);
        sb.append(", episodiosPorTemp=").append(episodiosPorTemp);
        sb.append('}');
        return sb.toString();
    }

}
