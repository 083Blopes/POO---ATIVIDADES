package Calculadora;

public class MainCalculadora {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        double num1 = 10;
        double num2 = 5;

        System.out.println("Soma: " + calculadora.somar(num1, num2));
        System.out.println("Subtração: " + calculadora.subtrair(num1, num2));
        System.out.println("Multiplicação: " + calculadora.multiplicar(num1, num2));
        System.out.println("Divisão: " + calculadora.dividir(num1, num2));

        // Testando divisão por zero
        System.out.println("Divisão por zero: " + calculadora.dividir(num1, 0));
    }
    
}
