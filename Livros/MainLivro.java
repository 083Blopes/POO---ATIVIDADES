package Livros;

public class MainLivro {
    public static void main(String[] args) {

        Livro livro1 = new Livro();
        livro1.titulo = "O açucar e a fome";
        livro1.autor = "Robert Linhart";
        livro1.numeroPaginas = 240;
        livro1.disponivel = true;

        Livro livro2 = new Livro();
        livro2.titulo = "O Capital";
        livro2.autor = "Karl Marx";
        livro2.numeroPaginas = 1200;
        livro2.disponivel = false;

        Livro livro3 = new Livro();
        livro3.titulo = "A revolução dos bichos";
        livro3.autor = "George Orwell";
        livro3.numeroPaginas = 112;
        livro3.disponivel = true;

        livro1.mostrarDetalhes();
        livro1.abrirLivro();
        livro1.fecharLivro();
        System.out.println("================================");

        livro2.mostrarDetalhes();
        livro2.abrirLivro();
        livro2.fecharLivro();
        System.out.println("================================");

        livro3.mostrarDetalhes();
        livro3.abrirLivro();
        livro3.fecharLivro();
        System.out.println("================================");
    }
    
}
