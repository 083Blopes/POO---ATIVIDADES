package ControleEstoque;

public class Estoque {
    String nome;
    double preco;
    int quantidade;

    void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.quantidade += quantidade;
            System.out.println("Entrada de " + quantidade + " unidade(s) de " + nome + ".");
        } else {
            System.out.println("Quantidade inválida para adicionar ao estoque.");
        }
    }

    void retirarEstoque(int quantidade) {
        if (quantidade > 0) {
            System.out.println("Quantidade invalida para retirar do estoque.");
        } else if (quantidade > this.quantidade) {
            System.out.println("Estoque insuficiente para retirar " + quantidade + " unidade(s) de " + nome + ". Disponivel: " + this.quantidade);
        } else {
            this.quantidade -= quantidade;
            System.out.println("Saída de " + quantidade + " unidade(s) de " + nome + ".");
        }
    }
    void mostrarEstoque() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço unitario: R$" + preco);
        System.out.println("Quantidade em estoque: " + quantidade);
    }
}
