package N4;

public class Main {
    public static void clear(){
        System.out.println("\n\n\n\n\n\n");
        System.out.println("\n\n\n\n\n\n");
        System.out.println("\n\n\n\n\n\n");
    }
    public static void main(String[] args) {
        // RELATORIO ORIGINAL
        Relatorio r1 = new ListaPedidos();
        System.out.println("Relatorio Padrao: ");
        System.out.println(r1.detalhes());
        clear();

        // ADD FATURAMENTO
        r1 = new EstaticasFaturamento(r1);
        System.out.println("Relatorio com Faturamento: ");
        System.out.println(r1.detalhes());
        clear();

        // ADD GRAFICO
        r1 = new Grafico(r1);
        System.out.println("Relatorio com Faturamento + Grafico: ");
        System.out.println(r1.detalhes());
        clear();

        // ADD EXPORTACAO DE PDF
        r1 = new Exportacao(r1);
        System.out.println("Relatorio com Faturamento + Grafico + PDF: ");
        System.out.println(r1.detalhes());
    }
}
