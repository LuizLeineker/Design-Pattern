package N1;

public class Maritimo extends Transporte {


    public Maritimo(String nome, String material, Double peso, Double comprimento, Double distancia, Double valor_base) {
        super(nome, material, peso, comprimento, distancia, valor_base);
    }

    @Override
    public Double calcularTarifas(){
        return getValor_base() * (0.16 * getDistancia() * getComprimento());
    }
}
