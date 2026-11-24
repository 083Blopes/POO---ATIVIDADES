package Lampada;

public class MainLampada {
    public static void main(String[] args) {
        Lampada lampada1 = new Lampada();
        Lampada lampada2 = new Lampada();

        lampada1.cor = "Vermelho";
        lampada1.potencia = 60;
        
        lampada2.cor = "Azul";
        lampada2.potencia = 80;
        
        lampada1.ligar();
        lampada2.desligar();

        lampada1.exibirStatus();
        System.out.println("================================");
        lampada2.exibirStatus();
        System.out.println("================================");
    }
}
