import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Cofrinho meuCofrinho = new Cofrinho();

        while (true) {

            // Menu visual estilizado
            System.out.println();
            System.out.println("┌───────────────────────────────────────────┐");
            System.out.println("│                COFRINHO                   │");
            System.out.println("├───────────────────────────────────────────┤");
            System.out.println("│  1  │ Inserir moeda                       │");
            System.out.println("│  2  │ Remover moeda                       │");
            System.out.println("│  3  │ Exibir moedas                       │");
            System.out.println("│  4  │ Calcular total em Real              │");
            System.out.println("│  0  │ Sair                                │");
            System.out.println("└───────────────────────────────────────────┘");
            System.out.print("Escolha uma opção: ");

            // Lê a opção como texto para evitar erros do nextInt()
            String linha = input.nextLine().trim();

            if (linha.isEmpty()) {
                System.out.println("Digite uma opção válida.");
                continue;
            }

            int escolha;
            try {
                escolha = Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número.");
                continue;
            }

            switch (escolha) {

                case 1:
                    // Inserção de moeda
                    System.out.println("\nSelecione o tipo da moeda:");
                    System.out.println("1 - Real");
                    System.out.println("2 - Dólar");
                    System.out.println("3 - Euro");
                    System.out.print("Tipo: ");

                    String tipoStr = input.nextLine().trim();
                    int tipoAdd;

                    try {
                        tipoAdd = Integer.parseInt(tipoStr);
                    } catch (NumberFormatException e) {
                        System.out.println("Tipo inválido.");
                        break;
                    }

                    System.out.print("Valor: ");
                    String valorAddStr = input.nextLine().trim();
                    double valorAdd;

                    try {
                        valorAdd = Double.parseDouble(valorAddStr);

                        // Não permite valores zero ou negativos
                        if (valorAdd <= 0) {
                            System.out.println("O valor deve ser maior que zero.");
                            break;
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Valor inválido.");
                        break;
                    }

                    Moeda nova = criarMoeda(tipoAdd, valorAdd);
                    if (nova != null) meuCofrinho.inserirMoeda(nova);
                    break;

                case 2:
                    // Remoção de moeda igual à que foi inserida
                    System.out.println("\nSelecione o tipo da moeda:");
                    System.out.println("1 - Real");
                    System.out.println("2 - Dólar");
                    System.out.println("3 - Euro");
                    System.out.print("Tipo: ");

                    String tipoRemStr = input.nextLine().trim();
                    int tipoRem;

                    try {
                        tipoRem = Integer.parseInt(tipoRemStr);
                    } catch (NumberFormatException e) {
                        System.out.println("Tipo inválido.");
                        break;
                    }

                    System.out.print("Valor: ");
                    String valorRemStr = input.nextLine().trim();
                    double valorRem;

                    try {
                        valorRem = Double.parseDouble(valorRemStr);

                        if (valorRem <= 0) {
                            System.out.println("O valor deve ser maior que zero.");
                            break;
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Valor inválido.");
                        break;
                    }

                    Moeda remover = criarMoeda(tipoRem, valorRem);
                    if (remover != null) meuCofrinho.deletarMoeda(remover);
                    break;

                case 3:
                    // Lista todas as moedas guardadas
                    meuCofrinho.mostrarMoedas();
                    break;

                case 4:
                    // Mostra o total convertido em Reais
                    System.out.printf("Total convertido: R$ %.2f\n",
                            meuCofrinho.calcularTotalEmReais());
                    break;

                case 0:
                    // Encerramento do programa
                    input.close();
                    return;

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    // Cria o objeto correto para o tipo selecionado
    private static Moeda criarMoeda(int tipo, double quantia) {
        switch (tipo) {
            case 1:
                return new Real(quantia);
            case 2:
                return new Dolar(quantia);
            case 3:
                return new Euro(quantia);
            default:
                System.out.println("Tipo inválido.");
                return null;
        }
    }
}
