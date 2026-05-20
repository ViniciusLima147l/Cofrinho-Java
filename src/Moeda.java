// Classe base para qualquer moeda
public abstract class Moeda {

    protected double quantia;

    public Moeda(double quantia) {
        this.quantia = quantia;
    }

    // Cada tipo de moeda mostra suas informações
    public abstract void exibir();

    // Cada moeda sabe como converter seu valor para Real
    public abstract double converterParaReal();

    public double getQuantia() {
        return quantia;
    }
}
