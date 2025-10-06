package N1;

public class Main {
    public static void main(String[] args) {
        // Optei por usar um valor inicial para as  entregas, se quiser deixar um valor nulo é so colocar 1 em valor base.
        // Fretes com valores genericos
        Transporte frete1 = new Terrestre("sacos de areia", "pano", 15.00, 0.30, 43.57, 74.00);
        Transporte frete2 = new Terrestre("vaso de flor", "ceramica", 5.00, 0.20, 7.00, 13.00);

        Transporte frete3 = new Maritimo("patos de borracha", "plastico", 0.30, 0.10, 13.56, 5.60);

        Transporte frete4 = new Aereo("porta de carro", "alumínio", 155.00, 2.00, 850.00, 89.90);
        Transporte frete5 = new Aereo("pneu 4x4", "borracha", 30.00, 0.30, 5.6, 18.50);

        Transporte frete6 = new Terrestre("ferramentas", "ferro", 18.00, 0.15, 22.87, 120.99);


        // Frete total com tarifas:
        System.out.println("\n\nValores Genericos:" );
        System.out.println("frete 1: R$ " + String.format("%.2f", frete1.calcularTarifas()));
        System.out.println("frete 2: R$ " + String.format("%.2f", frete2.calcularTarifas()));
        System.out.println("frete 3: R$ " + String.format("%.2f", frete3.calcularTarifas()));
        System.out.println("frete 4: R$ " + String.format("%.2f", frete4.calcularTarifas()));
        System.out.println("frete 5: R$ " + String.format("%.2f", frete5.calcularTarifas()));
        System.out.println("frete 6: R$ " + String.format("%.2f", frete6.calcularTarifas()));


        // VALORES IGUAIS - MESMO FRETE COM MESMO PARAMETROS, SÓ MUDA O TIPO DE TRANSPORTE
        Transporte frete7 = new Terrestre("vaso de flor", "ceramica", 5.00, 5.00, 5.00, 1.00);
        Transporte frete8 = new Aereo("vaso de flor", "ceramica", 5.00, 5.00, 5.00, 1.00);
        Transporte frete9 = new Maritimo("vaso de flor", "ceramica", 5.00, 5.00, 5.00, 1.00);

        System.out.println("\n\nValores Padrão:" );
        System.out.println("Terrestre R$ " + String.format("%.2f", frete7.calcularTarifas()));
        System.out.println("Aereo: R$ " + String.format("%.2f", frete8.calcularTarifas()));
        System.out.println("Maritimo: R$ " + String.format("%.2f", frete9.calcularTarifas()));
    }
}
