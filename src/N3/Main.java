package N3;

public class Main {
    public static void main(String[] args) {

        // Tópicos
        Topico politica = new Topico("Política");
        Topico esportes = new Topico("Esportes");
        Topico tecnologia = new Topico("Tecnologia");

        // Criando leitores
        Leitor leitor1 = new Leitor("José");
        Leitor leitor2 = new Leitor("Roberto");
        Leitor leitor3 = new Leitor("Alyson");
        Leitor leitor4 = new Leitor("Claudia");

        // Para receber a notificação atribuimos cada leitor a um tema respectivo
        politica.atribuirLeitor(leitor1);

        esportes.atribuirLeitor(leitor1);
        esportes.atribuirLeitor(leitor2);
        esportes.atribuirLeitor(leitor4);

        tecnologia.atribuirLeitor(leitor2);
        tecnologia.atribuirLeitor(leitor3);

        // Criando uma nova noticia
        politica.publicarNoticia("Em breve nova eleicao... ");
        esportes.publicarNoticia("Ronaldo marcar 5 gols contra a espanha! ");
        tecnologia.publicarNoticia("Youtube lança nova ferramenta de edição. ");
        tecnologia.publicarNoticia("XBOX gamepass aumenta o valor em 100%. ");
    }
}
