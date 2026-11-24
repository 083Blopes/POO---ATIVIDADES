package Celulares;

public class MainCelular {
    public static void main(String[] args) {
        // 1. Criação de dois objetos da classe Celular
        Celular celular1 = new Celular();
        Celular celular2 = new Celular();

        // 2. Atribuição de informações diferentes a cada celular
        celular1.marca = "Xiaomi";
        celular1.modelo = "12S";
        celular1.bateria = 42;

        celular2.marca = "Samsung";
        celular2.modelo = "Galaxy S24";
        celular2.bateria = 18;

        // 3. Apresentação das informações dos dois aparelhos
        celular1.ligar();
        celular1.exibirInformacoes();
        System.out.println("-----------------------------------");

        celular2.ligar();
        celular2.exibirInformacoes();
        System.out.println("-----------------------------------");

        // 4. Simulação do carregamento da bateria de cada celular
        celular1.carregarBateria();
        celular2.carregarBateria();
        System.out.println("-----------------------------------");

        // Confirmação dos níveis de bateria atualizados
        celular1.exibirInformacoes();
        System.out.println("-----------------------------------");
        celular2.exibirInformacoes();
    }
}