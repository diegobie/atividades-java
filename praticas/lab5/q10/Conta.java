
package q10;


interface Conta {
    double getSaldo();
    void deposita(double valor);
    void retira(double valor);
    void atualiza(double taxaSelic);
}

class ContaCorrente implements Conta{
    private double saldo;

    public double getSaldo() {
        return saldo;
    }
    public void deposita(double valor){
        saldo+=valor;
    }
    public void retira(double valor){
        saldo-=valor;
    }
    public void atualiza(double taxaSelic){
        saldo+= saldo*taxaSelic;
    }
    public double calculaTributos(){
        return this.saldo*0.01;
    }
}
class ContaPoupanca implements Conta{
private double saldo;

    public double getSaldo() {
        return saldo;
    }
    public void deposita(double valor){
        saldo+=valor;
    }
    public void retira(double valor){
        saldo-=valor;
    }
    public void atualiza(double taxaSelic){
        saldo+= saldo*taxaSelic;
    }
}
class TestaTributavel{
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente();
        //cc.setSaldo(1000);
        cc.deposita(500);
        ContaPoupanca cPoupanca = new ContaPoupanca();
        cPoupanca.deposita(700);
        System.out.println(cc.calculaTributos());
        cPoupanca.atualiza(1.2);
        System.out.println(cPoupanca.getSaldo());
        System.out.println(cc.getSaldo());
    }
}