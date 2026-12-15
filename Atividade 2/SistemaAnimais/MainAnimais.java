package SistemaAnimais;

public class MainAnimais {
    public static void main(String[] args) {
        
        Cachorro cachorro = new Cachorro("Rex", 3, "Labrador");
        Gato gato = new Gato("Mingau", 2, "Branco");

        cachorro.exibirDados();
        cachorro.emitirSom();
        System.out.println("-----------------------------------");
        gato.exibirDados();
        gato.emitirSom();
    }
}
