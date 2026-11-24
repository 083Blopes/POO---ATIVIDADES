package Carro;
    
public class mainCarro {
    public static void main(String[] args) {
        carro carro1 = new carro();

        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.ano = 2026;
        
        carro1.exibirInformacoes();
        carro1.ligar();
        carro1.desligar();
    
    }
}

