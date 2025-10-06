package N2;

public class Cartao implements Pagamento {
    @Override
    public void efetuarPagamento(double valor) {
        System.out.println(String.format("%.2f", valor) + " R$ - Pagamento em Cartão de Credito.");
    }
}
