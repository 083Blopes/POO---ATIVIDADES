package SistemaFuncionarios;

class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public double calcularSalario() {
        return salario;
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.printf("Salário base: R$ %.2f%n", salario);
        System.out.printf("Salário final: R$ %.2f%n", calcularSalario());
    }
}

class Gerente extends Funcionario {
    private double bonus;

    public Gerente(String nome, double salario, double bonus) {
        super(nome, salario);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    @Override
    public double calcularSalario() {
        return getSalario() + bonus;
    }

    @Override
    public void exibirDados() {
        System.out.println("Cargo: Gerente");
        System.out.println("Nome: " + getNome());
        System.out.printf("Salário base: R$ %.2f%n", getSalario());
        System.out.printf("Bônus: R$ %.2f%n", bonus);
        System.out.printf("Salário final: R$ %.2f%n", calcularSalario());
    }
}

class Vendedor extends Funcionario {
    private double comissao;

    public Vendedor(String nome, double salario, double comissao) {
        super(nome, salario);
        this.comissao = comissao;
    }

    public double getComissao() {
        return comissao;
    }

    public void setComissao(double comissao) {
        this.comissao = comissao;
    }

    @Override
    public double calcularSalario() {
        return getSalario() + comissao;
    }

    @Override
    public void exibirDados() {
        System.out.println("Cargo: Vendedor");
        System.out.println("Nome: " + getNome());
        System.out.printf("Salário base: R$ %.2f%n", getSalario());
        System.out.printf("Comissão: R$ %.2f%n", comissao);
        System.out.printf("Salário final: R$ %.2f%n", calcularSalario());
    }
}
