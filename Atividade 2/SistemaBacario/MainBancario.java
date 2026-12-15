package SistemaBacario;

public class MainBancario {
    public static void main(String[] args) {
        
        ContaCorrente contaCorrente = new ContaCorrente("Carlos Silva", 1000.00, 5.00);
        ContaPoupanca contaPoupanca = new ContaPoupanca("Ana Souza", 1500.00, 0.50);

        contaCorrente.exibirSaldo();
        
        System.out.println("-----------------------------------");
        
        contaCorrente.depositar(500.00);
        contaCorrente.sacar(200.00); 

        System.out.println("-----------------------------------");
        
        contaCorrente.exibirSaldo();
        
        System.out.println("-----------------------------------");

        contaPoupanca.exibirSaldo();
        
        System.out.println("-----------------------------------");
        
        contaPoupanca.depositar(300.00);
        contaPoupanca.sacar(400.00);

        System.out.println("-----------------------------------");
        
        contaPoupanca.exibirSaldo();
    }
}
