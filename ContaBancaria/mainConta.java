public class mainConta {
    public static void main(String[] args){
        contaBancaria conta1 = new contaBancaria();

        conta1.titular = "Brayan";
        conta1.numeroConta = 123456;
        conta1.saldo = 1000.00;

        conta1.exibirSaldo();
        conta1.depositar(500.00);
        conta1.sacar(200.00);

        conta1.exibirSaldo();
    }
    
}
