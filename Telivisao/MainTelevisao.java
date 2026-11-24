package Telivisao;

public class MainTelevisao {
    public static void main(String[] args) {
        // 1 e 2. Criação do objeto Televisao e atribuição de valores iniciais
        Televisao tv = new Televisao();
        tv.marca = "LG";
        tv.volume = 99;
        tv.canal = 5;

        // 3. Simulação de aumentar/diminuir volume (testando limite 0..100) e mudar de canal
        tv.aumentarVolume(); // vai para 100
        tv.aumentarVolume(); // bloqueia pois já está em 100
        tv.diminuirVolume(); // volta para 99
        tv.mudarCanal(3);

        // 4. Exibição das informações atualizadas da televisão
        tv.exibirInformacoes();
    }
}