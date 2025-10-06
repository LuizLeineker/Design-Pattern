package N2;

public class Boleto implements Pagamento {
    @Override
    public void efetuarPagamento(double valor) {
        System.out.println(String.format("%.2f", valor) + " R$ - Boleto Bancario.");
    }
}
