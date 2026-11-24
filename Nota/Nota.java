package Nota;

public class Nota {
    String nome;
    double nota1;
    double nota2;

    double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    void exibirResultado() {
        double media = calcularMedia();
        String siutacao = (media >= 7) ? "Aprovado" : "Reprovado";

        System.out.println("Aluno: " + nome);
        System.out.println("nota 1: " + nota1);
        System.out.println("nota 2: " + nota2);
        System.out.println("Média: " + media);
        System.out.println("Situação: " + siutacao);
    }
}
