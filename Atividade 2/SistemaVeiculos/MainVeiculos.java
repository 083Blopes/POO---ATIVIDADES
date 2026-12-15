package SistemaVeiculos;

public class MainVeiculos {
    public static void main(String[] args) {
      
        Carro carro = new Carro("Toyota", "Corolla", 2024, 4);
        Moto moto = new Moto("Honda", "CB 500F", 2023, 500);

        carro.exibirInformacoes();
        carro.ligar();
        System.out.println("-----------------------------------");
        moto.exibirInformacoes();
        moto.ligar();
    }
}
