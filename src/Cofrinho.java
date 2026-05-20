import java.util.ArrayList;

public class Cofrinho {

    // Lista onde todas as moedas ficam guardadas
    private ArrayList<Moeda> listaMoedas = new ArrayList<>();

    // Adiciona uma moeda ao cofrinho
    public void inserirMoeda(Moeda m) {
        listaMoedas.add(m);
    }

    // Remove uma moeda apenas se o valor e o tipo forem exatamente iguais
    public void deletarMoeda(Moeda m) {
        listaMoedas.removeIf(item ->
            item.getClass() == m.getClass() &&
            item.getQuantia() == m.getQuantia()
        );
    }

    // Exibe todas as moedas armazenadas
    public void mostrarMoedas() {
        if (listaMoedas.isEmpty()) {
            System.out.println("Nenhuma moeda no cofrinho.");
            return;
        }

        for (Moeda m : listaMoedas) {
            m.exibir();
        }
    }

    // Calcula o total convertido para Real
    public double calcularTotalEmReais() {
        double acumulado = 0;

        for (Moeda m : listaMoedas) {
            acumulado += m.converterParaReal();
        }

        return acumulado;
    }
}
