package Lampada;

public class Lampada {
    String cor;
    int potencia;
    boolean ligada;

    void ligar() {
        ligada = true;
    }

    void desligar() {
        ligada = false;
    }

    void exibirStatus() {
        String status = ligada ? "Ligada" : "Desligada";
        System.out.println("Cor: " + cor);
        System.out.println("Potência: " + potencia + "W");
        System.out.println("Status: " + status);
    }
}
