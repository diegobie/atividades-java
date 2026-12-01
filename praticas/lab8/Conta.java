
public abstract class Conta{
    protected int id;
    protected  String nome;
    protected  float saldo;

    
    

    @Override
    public String toString() {
        return "Conta [id=" + id + ", nome=" + nome + ", saldo=" + saldo + "]";
    }
    public Conta(){

    }
    public float verificaSaldo(){
        return saldo;
    }
    public boolean retira(float valor){
        if(valor<=saldo){
            saldo-=valor;
            return true;
        }
        return false;

    }
    public void deposita(float valor){
        saldo+=valor;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }
    
}