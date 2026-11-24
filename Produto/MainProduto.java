package Produto;

public class MainProduto {
    public static void main(String[] args) {
        // 4. Cadastro de três produtos diferentes usando o construtor
        Produto produto1 = new Produto("Notebook", 3499.90, 5);
        Produto produto2 = new Produto("Mouse sem fio", 129.50, 18);
        Produto produto3 = new Produto("Teclado mecânico", 289.00, 10);

        // Exibição dos dados dos três produtos
        produto1.exibirProduto();
        produto2.exibirProduto();
        produto3.exibirProduto();
    }
}