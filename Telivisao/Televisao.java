package Telivisao;

public class Televisao {

    String marca;
    int volume;
    int canal;

    void aumentarVolume() {
        if (volume < 100) {
            volume++;
        } else {
            System.out.println("Volume máximo atingido.");
        }
    }
    
    void diminuirVolume() {
        if (volume > 0) {
            volume--;
        } else {
            System.out.println("Volume mínimo atingido.");
        }
    } 

    void mudarCanal(int novoCanal) {
        if (novoCanal > 0) {
            canal = novoCanal;
        } else {
            System.out.println("Canal inválido.");
        }
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Volume: " + volume);
        System.out.println("Canal: " + canal);
    }
}
