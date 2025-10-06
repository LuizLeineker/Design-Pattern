package N4;

public class Grafico extends RelatorioDecorator {
    //CONSTRUTOR
    public Grafico(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String detalhes() {
        return relatorio.detalhes() + "\nGraficos: (/) (--/)"; // simulando um grafico
    }
}
