public class teste {
    public static void main(String[] args) {
        ContaEspecial contaEspecial = new ContaEspecial();
        contaEspecial.setId(1);
        contaEspecial.setNome("diego");
        contaEspecial.setSaldo(1000);
        contaEspecial.setLimite(500);

        System.out.println(contaEspecial);
        contaEspecial.verificaSaldo();
        contaEspecial.retira(1200);
        System.out.println(contaEspecial);


        ContaPoupanca contaPoupanca = new ContaPoupanca();
            contaPoupanca.setId(2);
            contaPoupanca.setNome("julia");
            contaPoupanca.setSaldo(1000);
            contaPoupanca.setRendimento(14);

            System.out.println(contaPoupanca);
            System.out.println("rendimento é de: "+contaPoupanca.calculaRendimento());
            
    }
}

