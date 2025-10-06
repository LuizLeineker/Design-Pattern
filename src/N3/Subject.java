package N3;

public interface Subject {
    void atribuirLeitor(Observer leitor);
    void notificarLeitor(String noticia);
}