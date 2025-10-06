package N2;

public class PagamentoFactory {
    public static Pagamento criarPagamento(String metodo){
        switch (metodo.trim().toLowerCase()){
            case "pix":
                return new Pix();
            case "cartao credito":
                return new Cartao();
            case "boleto":
                return new Boleto();
            default:
                System.out.println("Metodo invalido");
                return null;
        }
    }
}
