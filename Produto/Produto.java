package Produto;

public class Produto {
    String nome;
    double preco;
    int quantidade;

    // 1. Construtor para inicializar os dados do produto
    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // 2. Método para calcular o valor total do estoque do produto
    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    // 3. Método para apresentar as informações do produto
    public void exibirProduto() {
        System.out.println("Produto: " + nome);
        System.out.printf("Preço unitário: R$ %.2f%n", preco);
        System.out.println("Quantidade em estoque: " + quantidade);
        System.out.printf("Valor total em estoque: R$ %.2f%n", calcularValorEstoque());
        System.out.println("-----------------------------------");
    }

    // Desafio opcional: aplicar desconto percentual (ex.: 10 para 10%)
    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            preco = preco - (preco * (percentual / 100.0));
        }
    }
}