package N4;

public class EstaticasFaturamento extends RelatorioDecorator {
    //CONSTRUTOR
    public EstaticasFaturamento(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String detalhes() {
        return relatorio.detalhes() + "\nFaturamento: 120k/ms"; // dados simulando "faturamento"
    }
}
