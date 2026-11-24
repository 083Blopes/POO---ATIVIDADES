package Carro;

public class carro{ 
    
    String marca;
    String modelo;
    int ano;

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }

    void ligar() {
        System.out.println("O carro está ligado.");
    }

    void desligar() {
        System.out.println("O carro está desligado.");
    }

}
