package Cachorro;

public class Cachorro {
    String nome;
    String raca;
    int idade;

    void latir() {
        System.out.println("Au Au!");
    }

    void brincar() {
        System.out.println (nome + " (" + raca + ") está brincando!");
    }

    void exibirDadaos() {
        System.out.println("Nome: " + nome);
        System.out.println("Raça: " + raca);
        System.out.println("Idade: " + idade + " anos");
    }
}


