

interface Tributavel {
    double calculaTributos();   
}
class Conta{
    protected double saldo;
    public Conta(){

    }
    public Conta(double saldo){
        this.saldo=saldo;
    }
    public void deposita(double valor){
        saldo+=valor;
    }
    
}

class ContaCorrente extends Conta implements Tributavel{
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public double calculaTributos(){
        return this.saldo*0.01;
    }
}

class SeguroDeVida implements Tributavel{
    public double calculaTributos(){
        return 42;
    }
}



class TestaTributavel{
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente();
        //cc.setSaldo(1000);
        cc.deposita(100);
        Tributavel t = cc;
        System.out.println(t.calculaTributos());
    }
}