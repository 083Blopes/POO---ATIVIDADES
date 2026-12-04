package SistemaAnimais;

public class MainAnimais {
    public static void main(String[] args) {
        // 1. Criação individual dos objetos Cachorro e Gato utilizando os construtores
        Cachorro cachorro = new Cachorro("Rex", 3, "Labrador");
        Gato gato = new Gato("Mingau", 2, "Branco");

        // 2. Execução dos métodos para exibir os dados e emitir o som de cada animal
        cachorro.exibirDados();
        cachorro.emitirSom();
        System.out.println("-----------------------------------");
        gato.exibirDados();
        gato.emitirSom();
    }
}
