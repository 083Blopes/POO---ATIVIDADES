package SistemaBiblioteca;

public class MainBiblioteca {
    public static void main(String[] args) {
       
        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        Livro livro2 = new Livro("O Pequeno Príncipe", 1943, "Antoine de Saint-Exupéry");

        Revista revista1 = new Revista("Superinteressante", 2025, 472);
        Revista revista2 = new Revista("National Geographic", 2026, 310);

        livro1.exibirInformacoes();
        System.out.println("-----------------------------------");
        livro2.exibirInformacoes();
        System.out.println("-----------------------------------");
        revista1.exibirInformacoes();
        System.out.println("-----------------------------------");
        revista2.exibirInformacoes();
    }
}
