public class Main {

    public static void main(String[] args) {

        PagamentoCartao pagamentoCartao = new PagamentoCartao();
        pagamentoCartao.setNumeroCartao("1234 5678 9012 3456");
        pagamentoCartao.setTitular("Luiz Gustavo");

        PagamentoPix pagamentoPix = new PagamentoPix();
        pagamentoPix.setChavePix("luiz@email.com");
        pagamentoPix.setNomeTitular("Luiz Gustavo");

        pagamentoCartao.realizarPagamento(150);
        pagamentoPix.realizarPagamento(75);

    }
}