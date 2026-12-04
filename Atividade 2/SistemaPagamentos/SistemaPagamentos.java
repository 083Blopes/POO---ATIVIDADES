package SistemaPagamentos;

class Pagamento {
    private double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void processarPagamento() {
        System.out.println("Pagamento realizado");
    }

    public void exibirComprovante() {
        System.out.printf("Valor pago: R$ %.2f%n", valor);
    }
}

class PagamentoPix extends Pagamento {
    private String chavePix;

    public PagamentoPix(double valor, String chavePix) {
        super(valor);
        this.chavePix = chavePix;
    }

    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via Pix realizado");
    }

    @Override
    public void exibirComprovante() {
        System.out.println("=== Comprovante de Pagamento ===");
        System.out.println("Forma de pagamento: Pix");
        System.out.println("Chave Pix: " + chavePix);
        System.out.printf("Valor pago: R$ %.2f%n", getValor());
        System.out.println("================================");
    }
}

class PagamentoCartao extends Pagamento {
    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = numeroParcelas;
    }

    public int getNumeroParcelas() {
        return numeroParcelas;
    }

    public void setNumeroParcelas(int numeroParcelas) {
        this.numeroParcelas = numeroParcelas;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via cartão realizado");
    }

    @Override
    public void exibirComprovante() {
        System.out.println("=== Comprovante de Pagamento ===");
        System.out.println("Forma de pagamento: Cartão");
        System.out.printf("Valor total: R$ %.2f%n", getValor());
        System.out.println("Número de parcelas: " + numeroParcelas + "x");
        if (numeroParcelas > 0) {
            System.out.printf("Valor por parcela: R$ %.2f%n", getValor() / numeroParcelas);
        }
        System.out.println("================================");
    }
}
