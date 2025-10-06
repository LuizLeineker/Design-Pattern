package N1;

public class Aereo extends Transporte {


    public Aereo(String nome, String material, Double peso, Double comprimento, Double distancia, Double valor_base) {
        super(nome, material, peso, comprimento, distancia, valor_base);
    }

    @Override
    public Double calcularTarifas(){
        return getValor_base() * (1.25 * getPeso());
    }
}
