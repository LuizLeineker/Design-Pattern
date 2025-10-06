package N4;
// Usamos o Condiment para poder acrescentar mais coisas ao Relatorio, alterando os detalhes.
public abstract class RelatorioDecorator implements Relatorio {
    protected Relatorio relatorio;
    public RelatorioDecorator(Relatorio relatorio) {
        this.relatorio=relatorio;
    }
}
