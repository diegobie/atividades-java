public class ContaPoupanca extends Conta{
    private float rendimento;

    public float calculaRendimento(){
        return saldo*rendimento/100;
    }

    public float getRendimento() {
        return rendimento;
    }

    public void setRendimento(float rendimento) {
        this.rendimento = rendimento;
    }

    @Override
    public String toString() {
        return "ContaPoupanca [id=" + id + ", rendimento=" + rendimento + ", nome=" + nome + ", saldo=" + (saldo+calculaRendimento()) + "]";
    }

    
}
