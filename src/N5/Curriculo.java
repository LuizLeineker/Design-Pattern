package N5;


public class Curriculo extends Documento {
    // Construtor Inicial
    public Curriculo(){

    }
    // Construtor para Clonagem
    public Curriculo(Curriculo curriculo) {
        super(curriculo);
    }


    @Override
    public Prototype clone() {
        return new Curriculo(this);
    }

    @Override
    public void exibir() {
        System.out.println(this.title);
        System.out.println(this.name);
        System.out.println(this.color);
        System.out.println(this.fontSize);
        System.out.println(this.fontFamily);
        System.out.println(this.fontColor);
    }
}
