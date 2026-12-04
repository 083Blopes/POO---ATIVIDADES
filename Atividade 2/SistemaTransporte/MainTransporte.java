package SistemaTransporte;

public class MainTransporte {
    public static void main(String[] args) {
        // 1. Criação individual de dois objetos Onibus e dois objetos Bicicleta
        Onibus onibus1 = new Onibus("Mercedes-Benz OF-1721", 45, 5.20);
        Onibus onibus2 = new Onibus("Marcopolo Paradiso G8", 52, 42.50);

        Bicicleta bicicleta1 = new Bicicleta("Caloi Explorer", 1, "Mountain Bike");
        Bicicleta bicicleta2 = new Bicicleta("Monark", 1, "Urbana");

        // 2. Execução dos métodos e exibição das informações de cada objeto no terminal
        onibus1.exibirInformacoes();
        onibus1.mover();
        System.out.println("-----------------------------------");
        onibus2.exibirInformacoes();
        onibus2.mover();
        System.out.println("-----------------------------------");
        bicicleta1.exibirInformacoes();
        bicicleta1.mover();
        System.out.println("-----------------------------------");
        bicicleta2.exibirInformacoes();
        bicicleta2.mover();
    }
}
