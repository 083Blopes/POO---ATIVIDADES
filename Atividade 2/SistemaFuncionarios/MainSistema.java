package SistemaFuncionarios;

public class MainSistema {
    public static void main(String[] args) {
        
        Gerente gerente = new Gerente("Carlos Silva", 5000.00, 1500.00);
        Vendedor vendedor = new Vendedor("Ana Souza", 2500.00, 800.00);

        gerente.exibirDados();
        System.out.println("-----------------------------------");
        vendedor.exibirDados();
        System.out.println("-----------------------------------");

        System.out.printf("Salário calculado do Gerente (%s): R$ %.2f%n", gerente.getNome(), gerente.calcularSalario());
        System.out.printf("Salário calculado do Vendedor (%s): R$ %.2f%n", vendedor.getNome(), vendedor.calcularSalario());
    }
}
