package N3;

import java.util.ArrayList;
import java.util.List;

public class Topico implements Subject {
    private String nome;
    private List<Observer> leitores = new ArrayList<>();

    public Topico(String nome) {
        this.nome = nome;
    }

    @Override
    public void atribuirLeitor(Observer novoLeitor) {
        leitores.add(novoLeitor);
    }


    @Override
    public void notificarLeitor(String noticia) {
        for (Observer leitor : leitores) {
            leitor.update();
        }
    }

    public void publicarNoticia(String noticia) {
        System.out.println("\nNova notícia publicada em " + nome + ": " + noticia);
        notificarLeitor(noticia);
    }

}
