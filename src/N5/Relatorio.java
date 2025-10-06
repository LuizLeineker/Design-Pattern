package N5;


public class Relatorio extends Documento {
    // Construtor Inicial
    public Relatorio(){

    }
    // Construtor para Clonagem
    public Relatorio(Relatorio relatorio) {
        super(relatorio);
    }


    @Override
    public Prototype clone() {
        return new Relatorio(this);
    }

    @Override
    public void exibir(){
        System.out.println("RELATORIO - " + this.title );
        System.out.println(this.color);
        System.out.println(this.fontSize);
        System.out.println(this.fontFamily);
        System.out.println(this.fontColor);
    }
}
