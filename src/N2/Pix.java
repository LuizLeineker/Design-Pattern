package N2;

// Pagamento é apenas a interface, cada tipo de pagamento implementa a interface.
public class Pix implements Pagamento {
    @Override
    public void efetuarPagamento(double valor) {
        System.out.println(String.format("%.2f", valor) + " R$ - Pagamento em PIX.");
    }
}
