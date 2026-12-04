package SistemaVeiculos;

public class MainVeiculos {
    public static void main(String[] args) {
        // 1. Criação individual dos objetos Carro e Moto utilizando os construtores
        Carro carro = new Carro("Toyota", "Corolla", 2024, 4);
        Moto moto = new Moto("Honda", "CB 500F", 2023, 500);

        // 2. Execução dos métodos para exibir as informações e ligar cada veículo
        carro.exibirInformacoes();
        carro.ligar();
        System.out.println("-----------------------------------");
        moto.exibirInformacoes();
        moto.ligar();
    }
}
