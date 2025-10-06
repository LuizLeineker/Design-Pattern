package N4;

public class Exportacao extends RelatorioDecorator {
    //CONSTRUTOR
    public Exportacao(Relatorio relatorio) {
        super(relatorio);
    }

    @Override
    public String detalhes() {
        return relatorio.detalhes() + "\nExportando o PDF";
    }
}
