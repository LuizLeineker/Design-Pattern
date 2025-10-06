package N5;


public class Comercial extends Documento {
    // Construtor Inicial
    public Comercial(){

    }
    // Construtor para Clonagem
    public Comercial(Comercial comercial) {
        super(comercial);
    }


    @Override
    public Prototype clone() {
        return new Comercial(this);
    }

    @Override
    public void exibir(){
        System.out.println("Comercial - " + this.title );
        System.out.println(this.name);
        System.out.println(this.color);
        System.out.println(this.fontSize);
        System.out.println(this.fontFamily);
        System.out.println(this.fontColor);
    }
}
