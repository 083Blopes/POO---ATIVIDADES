package ControleEstoque;

public class MainEstoque {
    public static void main(String[] args) {
        Estoque produto1 = new Estoque();
        produto1.nome = "Teclado Mecanico";
        produto1.preco = 250.00;
        produto1.quantidade = 10;

        Estoque produto2 = new Estoque();
        produto2.nome = "Mouse Gamer";
        produto2.preco = 150.00;
        produto2.quantidade = 5;

        produto1.adicionarEstoque(6);
        produto1.retirarEstoque(3);
        produto1.retirarEstoque(8);

        System.out.println("================================");

        produto2.adicionarEstoque(10);
        produto2.retirarEstoque(3);
        produto2.retirarEstoque(15);

        System.out.println("================================");

        produto1.mostrarEstoque();
        System.out.println("================================");
        produto2.mostrarEstoque();
        System.out.println("================================");
    }

}
