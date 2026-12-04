package SistemaBacario;

public class MainBancario {
    public static void main(String[] args) {
        // 1. Criação individual dos objetos ContaCorrente e ContaPoupanca
        ContaCorrente contaCorrente = new ContaCorrente("Carlos Silva", 1000.00, 5.00);
        ContaPoupanca contaPoupanca = new ContaPoupanca("Ana Souza", 1500.00, 0.50);

        // 2. Operações na Conta Corrente (depósito e saque com taxa fixa)
        contaCorrente.exibirSaldo();
        
        System.out.println("-----------------------------------");
        
        contaCorrente.depositar(500.00);
        contaCorrente.sacar(200.00); // desconta 200.00 + 5.00 de taxa

        System.out.println("-----------------------------------");
        
        contaCorrente.exibirSaldo();
        
        System.out.println("-----------------------------------");

        // 3. Operações na Conta Poupança (depósito e saque sem taxa)
        contaPoupanca.exibirSaldo();
        
        System.out.println("-----------------------------------");
        
        contaPoupanca.depositar(300.00);
        contaPoupanca.sacar(400.00); // sem cobrança de taxa

        System.out.println("-----------------------------------");
        
        contaPoupanca.exibirSaldo();
    }
}
