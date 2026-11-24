public class contaBancaria {

    String titular;
    int numeroConta;
    double saldo;

    void depositar(double valor) {
        if (valor > 0) {
            saldo = saldo + valor;
            System.out.println("Depósito realizado com sucesso! R$ " + valor);
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }
    
    void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo = saldo - valor;
            System.out.println("Saque realizado com sucesso! R$ " + valor);
        } else {
            System.out.println("Saldo insuficiente ou valor de saque inválido.");
        }
    }

    void exibirSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Número da Conta: " + numeroConta);
        System.out.println("Saldo Atual: R$ " + saldo);
    }
}

