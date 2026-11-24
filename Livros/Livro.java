package Livros;

public class Livro {
    
    String titulo;
    String autor;
    int numeroPaginas;
    boolean disponivel;
    boolean aberto;

    void abrirLivro() {
        aberto = true;
        System.out.println("O livro " + titulo + " foi aberto.");
    }

    void fecharLivro() {
        aberto = false;
        System.out.println("O livro " + titulo + " foi fechado.");
    }

    void mostrarDetalhes() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Número de páginas: " + numeroPaginas);
        System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
    }
}
