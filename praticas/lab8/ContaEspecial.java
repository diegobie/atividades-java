public class ContaEspecial extends Conta{
    private float limite;

    @Override
    public boolean retira(float valor){
        if(valor<=(saldo+limite)){
            saldo-=valor;
            return true;
        }
        return false;
    }
    @Override
    public float verificaSaldo(){
        return saldo+limite;
    }

    public float getLimite() {
        return limite;
    }

    public void setLimite(float limite) {
        this.limite = limite;
    }
    @Override
    public String toString() {
        return "ContaEspecial [id=" + id + ", limite=" + limite + ", nome=" + nome + ", saldo=" + verificaSaldo() + "]";
    }


}
