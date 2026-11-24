package Celulares;

public class Celular {
    String marca;
    String modelo;
    int bateria;

    void ligar() {
        System.out.println("O celular " + marca + " " + modelo + " está ligando...");
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
    }

    void carregarBateria() {
        bateria = 100;
        System.out.println("Bateria do " + modelo + " carregada para " + bateria + "%.");
    }
}