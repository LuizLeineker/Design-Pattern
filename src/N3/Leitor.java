package N3;

public class Leitor implements Observer {
    private String nome;

    // Construtor do Leitor/Observador
    public Leitor(String nome) {
        this.nome = nome;
    }

    @Override
    public void update() {
        System.out.println("Notificacao enviada para: " + nome);
    }
}