// Representa moeda Real
public class Real extends Moeda {

    public Real(double quantia) {
        super(quantia);
    }

    @Override
    public void exibir() {
        System.out.println("Real - R$ " + quantia);
    }

    @Override
    public double converterParaReal() {
        return quantia;
    }
}
