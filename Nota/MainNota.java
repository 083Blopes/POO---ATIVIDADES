package Nota;

public class MainNota {
    public static void main(String[] args) {
        Nota aluno1 = new Nota();
        Nota aluno2 = new Nota();
        Nota aluno3 = new Nota();

        aluno1.nome = "João";
        aluno1.nota1 = 8.5;
        aluno1.nota2 = 7.0;

        aluno2.nome = "Maria";
        aluno2.nota1 = 6.0;
        aluno2.nota2 = 5.5;

        aluno3.nome = "Pedro";
        aluno3.nota1 = 9.0;
        aluno3.nota2 = 8.5;

        aluno1.calcularMedia();
        aluno1.exibirResultado();
        System.out.println("================================");

        aluno2.calcularMedia();
        aluno2.exibirResultado();
        System.out.println("================================");

        aluno3.calcularMedia();
        aluno3.exibirResultado();
        System.out.println("================================");
    }
}
