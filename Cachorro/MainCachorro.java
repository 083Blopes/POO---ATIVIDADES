package Cachorro;

public class MainCachorro {
    public static void main(String[] args) {
        Cachorro cachorro1 = new Cachorro();
        Cachorro cachorro2 = new Cachorro();
        Cachorro cachorro3 = new Cachorro();

        cachorro1.nome = "Rex";
        cachorro1.raca = "Labrador";
        cachorro1.idade = 3;

        cachorro2.nome = "Bella";
        cachorro2.raca = "Golden Retriever";
        cachorro2.idade = 2;

        cachorro3.nome = "Max";
        cachorro3.raca = "German Shepherd";
        cachorro3.idade = 4;

        cachorro1.exibirDadaos();
        cachorro1.latir();
        cachorro1.brincar();
        System.out.println("================================");

        cachorro2.exibirDadaos();
        cachorro2.latir();
        cachorro2.brincar();
        System.out.println("================================");

        cachorro3.exibirDadaos();
        cachorro3.latir();
        cachorro3.brincar();
        System.out.println("================================");
    }
}
