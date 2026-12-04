package SistemaBacario;

class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("Depósito de R$ %.2f realizado na conta de %s.%n", valor, titular);
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.printf("Saque de R$ %.2f realizado na conta de %s.%n", valor, titular);
        } else {
            System.out.println("Saldo insuficiente ou valor de saque inválido.");
        }
    }

    public void exibirSaldo() {
        System.out.println("Titular: " + titular);
        System.out.printf("Saldo atual: R$ %.2f%n", saldo);
    }
}

class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    public double getTaxaSaque() {
        return taxaSaque;
    }

    public void setTaxaSaque(double taxaSaque) {
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        double totalDesconto = valor + taxaSaque;
        if (valor > 0 && totalDesconto <= getSaldo()) {
            setSaldo(getSaldo() - totalDesconto);
            System.out.printf("Saque de R$ %.2f realizado na Conta Corrente de %s (taxa fixa: R$ %.2f).%n",
                    valor, getTitular(), taxaSaque);
        } else {
            System.out.println("Saldo insuficiente (incluindo taxa de saque) ou valor inválido.");
        }
    }

    @Override
    public void exibirSaldo() {
        System.out.println("Tipo: Conta Corrente");
        System.out.println("Titular: " + getTitular());
        System.out.printf("Taxa fixa por saque: R$ %.2f%n", taxaSaque);
        System.out.printf("Saldo atual: R$ %.2f%n", getSaldo());
    }
}

class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void setTaxaRendimento(double taxaRendimento) {
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        if (valor > 0 && valor <= getSaldo()) {
            setSaldo(getSaldo() - valor);
            System.out.printf("Saque de R$ %.2f realizado na Conta Poupança de %s (sem cobrança de taxa).%n",
                    valor, getTitular());
        } else {
            System.out.println("Saldo insuficiente ou valor de saque inválido.");
        }
    }

    @Override
    public void exibirSaldo() {
        System.out.println("Tipo: Conta Poupança");
        System.out.println("Titular: " + getTitular());
        System.out.printf("Taxa de rendimento: %.2f%%%n", taxaRendimento);
        System.out.printf("Saldo atual: R$ %.2f%n", getSaldo());
    }
}
