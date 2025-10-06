package N4;

public class ListaPedidos implements Relatorio {
    // Lista de Pedidos é a informaçao basica, pode adicionar mais coisas ao relatorio futuramente.
    @Override
    public String detalhes() {
        return "\nPedidos: \nCliente 1: ---- \nCliente 2: ----";  // dados genericos simulando uma lista de pedidos...

    }

}
