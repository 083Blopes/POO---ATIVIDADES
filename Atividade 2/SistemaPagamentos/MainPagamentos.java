package SistemaPagamentos;

public class MainPagamentos {
    public static void main(String[] args) {
        
        PagamentoPix pagamentoPix = new PagamentoPix(250.00, "cliente@email.com");
        PagamentoCartao pagamentoCartao = new PagamentoCartao(1200.00, 4);

        pagamentoPix.processarPagamento();
        pagamentoPix.exibirComprovante();
        System.out.println("-----------------------------------");
        pagamentoCartao.processarPagamento();
        pagamentoCartao.exibirComprovante();
    }
}
