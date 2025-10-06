package N2;

public class Main {
    public static void main(String[] args) {
        String metodo = "Cartao Credito";
        double valor = 79.90;

        Pagamento pagamento = PagamentoFactory.criarPagamento(metodo);
        pagamento.efetuarPagamento(valor);


        metodo = "Boleto";
        valor = 850.90;

        Pagamento pagamento2 = PagamentoFactory.criarPagamento(metodo);
        pagamento2.efetuarPagamento(valor);

    }
}
