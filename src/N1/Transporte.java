package N1;

public abstract class  Transporte {
    private String nome;        // nome do objeto -> peça automotiva, pneus...
    private String material;    // tipo do material que será transportado
    private Double peso;        // peso kg
    private Double comprimento; // metros - comprimento total do objeto
    private Double distancia;   // distancia km até o local da entrega
    private Double valor_base;  // valor inicial da entrega

    public Transporte(String nome, String material, Double peso, Double comprimento, Double distancia, Double valor_base) {
        this.nome = nome;
        this.material = material;
        this.peso = peso;
        this.comprimento = comprimento;
        this.distancia = distancia;
        this.valor_base = valor_base;
    }

    public abstract Double calcularTarifas();

    public Double getPeso() {
        return peso;
    }

    public Double getComprimento() {
        return comprimento;
    }

    public Double getDistancia() {
       return distancia;
    }

    public Double getValor_base() {
        return valor_base;
    }
}
