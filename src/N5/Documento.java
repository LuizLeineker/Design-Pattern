package N5;

public abstract class Documento implements Prototype {
    protected String title;
    protected String name;
    protected String color;
    protected String fontSize;
    protected String fontFamily;
    protected String fontColor;

    public Documento() {

    }
    public Documento(Documento documento) {
        this.title = documento.title;
        this.name = documento.name;
        this.color = documento.color;
        this.fontSize = documento.fontSize;
        this.fontFamily = documento.fontFamily;
        this.fontColor = documento.fontColor;
    }

    public Prototype clone() {
        return null;
    }


    public abstract void exibir();

}
