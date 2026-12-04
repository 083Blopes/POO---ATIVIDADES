package SistemaPagamentos;

public class MainPagamentos {
    public static void main(String[] args) {
        // 1. Criação individual de um objeto PagamentoPix e um PagamentoCartao
        PagamentoPix pagamentoPix = new PagamentoPix(250.00, "cliente@email.com");
        PagamentoCartao pagamentoCartao = new PagamentoCartao(1200.00, 4);

        // 2. Processamento dos pagamentos e exibição dos comprovantes no terminal
        pagamentoPix.processarPagamento();
        pagamentoPix.exibirComprovante();
        System.out.println("-----------------------------------");
        pagamentoCartao.processarPagamento();
        pagamentoCartao.exibirComprovante();
    }
}
