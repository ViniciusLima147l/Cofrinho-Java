// Representa moeda Euro
public class Euro extends Moeda {

    public Euro(double quantia) {
        super(quantia);
    }

    @Override
    public void exibir() {
        System.out.println("Euro - € " + quantia);
    }

    @Override
    public double converterParaReal() {
        // Conversão usando cotação fixa
        return quantia * 6.10;
    }
}
