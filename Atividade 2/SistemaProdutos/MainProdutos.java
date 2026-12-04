package SistemaProdutos;

public class MainProdutos {
    public static void main(String[] args) {
        // 1. Criação individual de dois objetos ProdutoEletronico e dois ProdutoAlimenticio
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook Gamer", 4500.00, 12);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Fone Bluetooth", 300.00, 6);

        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Arroz 5kg", 30.00, "15/10/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Café Torrado 500g", 20.00, "20/08/2027");

        // 2. Exibição do nome, preço original, desconto e preço final de cada produto
        eletronico1.exibirProduto();
        System.out.println("-----------------------------------");
        eletronico2.exibirProduto();
        System.out.println("-----------------------------------");
        alimento1.exibirProduto();
        System.out.println("-----------------------------------");
        alimento2.exibirProduto();
    }
}
