package Temperatura;

public class Temperatura {

    String marca;
    int temperatura;
    boolean ligado;

    void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado " + marca + " ligado.");
    }

    void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado " + marca + " desligado.");
    }

    void aumentarTemperatura() {
        if (!ligado) {
            System.out.println("O ar-condicionado está desligado. Ligue-o para alterar a temperatura.");
            return;
        }
        if (temperatura < 30) {
            temperatura++;
            System.out.println("Temperatura aumentada para: " + temperatura + " °C");
        } else {
            System.out.println("Temperatura máxima atingida (30 °C).");
        }
    }

    void diminuirTemperatura() {
        if (!ligado) {
            System.out.println("O ar-condicionado está desligado. Ligue-o para alterar a temperatura.");
            return;
        }
        if (temperatura > 16) {
            temperatura--;
            System.out.println("Temperatura diminuída para: " + temperatura + " °C");
        } else {
            System.out.println("Temperatura mínima atingida (16 °C).");
        }
    }

    void exibirInformacoes() {
        String status = ligado ? "Ligado" : "Desligado";
        System.out.println("Marca: " + marca);
        System.out.println("Temperatura: " + temperatura + " °C");
        System.out.println("Status: " + status);
    }
}
