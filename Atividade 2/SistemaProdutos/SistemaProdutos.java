package SistemaProdutos;

class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double calcularDesconto() {
        return 0.0;
    }

    public void exibirProduto() {
        double desconto = calcularDesconto();
        double precoFinal = preco - desconto;
        System.out.println("Produto: " + nome);
        System.out.printf("Preço original: R$ %.2f%n", preco);
        System.out.printf("Desconto: R$ %.2f%n", desconto);
        System.out.printf("Preço final: R$ %.2f%n", precoFinal);
    }
}

class ProdutoEletronico extends Produto {
    private int garantiaMeses;

    public ProdutoEletronico(String nome, double preco, int garantiaMeses) {
        super(nome, preco);
        this.garantiaMeses = garantiaMeses;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.10;
    }

    @Override
    public void exibirProduto() {
        double desconto = calcularDesconto();
        double precoFinal = getPreco() - desconto;
        System.out.println("Categoria: Produto Eletrônico");
        System.out.println("Nome: " + getNome());
        System.out.println("Garantia: " + garantiaMeses + " meses");
        System.out.printf("Preço original: R$ %.2f%n", getPreco());
        System.out.printf("Desconto (10%%): R$ %.2f%n", desconto);
        System.out.printf("Preço final: R$ %.2f%n", precoFinal);
    }
}

class ProdutoAlimenticio extends Produto {
    private String dataValidade;

    public ProdutoAlimenticio(String nome, double preco, String dataValidade) {
        super(nome, preco);
        this.dataValidade = dataValidade;
    }

    public String getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(String dataValidade) {
        this.dataValidade = dataValidade;
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.05;
    }

    @Override
    public void exibirProduto() {
        double desconto = calcularDesconto();
        double precoFinal = getPreco() - desconto;
        System.out.println("Categoria: Produto Alimentício");
        System.out.println("Nome: " + getNome());
        System.out.println("Data de validade: " + dataValidade);
        System.out.printf("Preço original: R$ %.2f%n", getPreco());
        System.out.printf("Desconto (5%%): R$ %.2f%n", desconto);
        System.out.printf("Preço final: R$ %.2f%n", precoFinal);
    }
}
