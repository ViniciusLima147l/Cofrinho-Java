// Representa moeda Dólar
public class Dolar extends Moeda {

    public Dolar(double quantia) {
        super(quantia);
    }

    @Override
    public void exibir() {
        System.out.println("Dólar - US$ " + quantia);
    }

    @Override
    public double converterParaReal() {
        // Conversão usando cotação fixa
        return quantia * 5.70;
    }
}
