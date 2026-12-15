package Temperatura;

public class MainTemperatura {
    public static void main(String[] args) {
        // 1 e 2. Criação do objeto e atribuição de valores iniciais
        Temperatura ar = new Temperatura();
        ar.marca = "LG";
        ar.temperatura = 29;
        ar.ligado = false;

        ar.exibirInformacoes();
        System.out.println("-----------------------------------");

        // 3. Demonstração dos métodos para ligar o aparelho
        ar.ligar();
        System.out.println("-----------------------------------");

        // 4. Aumentar e diminuir temperatura (testando limites entre 16 °C e 30 °C)
        ar.aumentarTemperatura(); // vai para 30 °C
        ar.aumentarTemperatura(); // bloqueia pois já está em 30 °C
        ar.diminuirTemperatura(); // volta para 29 °C

        System.out.println("-----------------------------------");
        ar.exibirInformacoes();
        System.out.println("-----------------------------------");

        // Teste do limite mínimo (16 °C)
        ar.temperatura = 17;
        ar.diminuirTemperatura(); // vai para 16 °C
        ar.diminuirTemperatura(); // bloqueia pois já está em 16 °C

        System.out.println("-----------------------------------");

        // Demonstração do método para desligar o aparelho
        ar.desligar();
        ar.exibirInformacoes();
    }
}
