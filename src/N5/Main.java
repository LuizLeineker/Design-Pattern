package N5;

public class Main {
    public static void clear(){
        System.out.println("\n\n\n\n\n\n");
        System.out.println("\n\n\n\n\n\n");
        System.out.println("\n\n\n\n\n\n");
    }

    public static void main(String[] args) {
        // Curriculo Original
        Curriculo modelo1 = new Curriculo();

        modelo1.title = "Curriculum Vitae";
        modelo1.name = "Joao Vitor da Silva"; //poderia ser iniciado com nulo e depois modificado
        modelo1.color = "Branco";
        modelo1.fontSize = "12pt";
        modelo1.fontFamily = "Arial";
        modelo1.fontColor = "Preto";

        // Clone do Curriculo
        Curriculo c1 = (Curriculo) modelo1.clone();
        c1.name = "Zé Augustinho Perreia Carneiro";
        c1.fontSize = "14pt";
        c1.fontFamily = "Verdana";
        c1.fontColor = "Azul";


        Curriculo c2 = (Curriculo) modelo1.clone();
        c2.name = "Maria Oliveira";
        c2.fontColor = "Verde";

        // Curriculos
        System.out.println("CURRICULOS: ");
        System.out.println("----------------------");
        modelo1.exibir();
        System.out.println("----------------------");
        c1.exibir();
        System.out.println("----------------------");
        c2.exibir();
        System.out.println("----------------------");
        clear();

        // ---------------------------------------------------------------------------------------------

        // Relatorio Original
        Relatorio modelo2 = new Relatorio();

        modelo2.title = "Finanças";
        modelo2.color = "Branco";
        modelo2.fontSize = "12pt";
        modelo2.fontFamily = "Arial";
        modelo2.fontColor = "Preto";

        // Clone do Relatorio
        Relatorio r1 = (Relatorio) modelo2.clone();
        r1.title = "Melhores Funcionarios";


        // Relatorios
        System.out.println("Relatorio Mensal: ");
        System.out.println("----------------------");
        modelo2.exibir();
        System.out.println("----------------------");
        r1.exibir();
        System.out.println("----------------------");
        clear();

        // ---------------------------------------------------------------------------------------------------


        // Proposta Comercial
        Comercial modelo3 = new Comercial();

        modelo3.title = "Parceria com Loja Local";
        modelo3.name = "Original Modas";
        modelo3.color = "Branco";
        modelo3.fontSize = "12pt";
        modelo3.fontFamily = "Arial";
        modelo3.fontColor = "Preto";

        // Clone da Proposta Original
        Comercial comercial = (Comercial) modelo3.clone();
        comercial.title = "Proposta Pequena";
        comercial.name = "NIKE";
        comercial.fontSize = "16pt";


        // Proposta
        System.out.println("Proposta Recebidas: ");
        System.out.println("----------------------");
        modelo3.exibir();
        System.out.println("----------------------");
        comercial.exibir();
        System.out.println("----------------------");
    }
}
