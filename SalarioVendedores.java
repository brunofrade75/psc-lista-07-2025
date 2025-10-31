import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] faixas = new int[9];

        List<Double> vendas = new ArrayList<>();
        System.out.println("Digite o valor das vendas brutas de cada vendedor (digite -1 para encerrar):");

        while (true) {
            double valor = entrada.nextDouble();
            if (valor == -1)
                break;
            vendas.add(valor);
        }

        for (double venda : vendas) {
            double salario = 200 + (venda * 0.09);

        if (salario >= 200 && salario < 300)
                faixas[0]++;
        else if (salario < 400)
                faixas[1]++;
        else if (salario < 500)
                faixas[2]++;
        else if (salario < 600)
                faixas[3]++;
        else if (salario < 700)
                faixas[4]++;
        else if (salario < 800)
                faixas[5]++;
        else if (salario < 900)
                faixas[6]++;
        else if (salario < 1000)
                faixas[7]++;
        else
                faixas[8]++;
        }

    System.out.println("\n Distribuição de salários dos vendedores:");
    System.out.printf("$200 - $299: %d%n", faixas[0]);
    System.out.printf("$300 - $399: %d%n", faixas[1]);
    System.out.printf("$400 - $499: %d%n", faixas[2]);
    System.out.printf("$500 - $599: %d%n", faixas[3]);
    System.out.printf("$600 - $699: %d%n", faixas[4]);
    System.out.printf("$700 - $799: %d%n", faixas[5]);
    System.out.printf("$800 - $899: %d%n", faixas[6]);
    System.out.printf("$900 - $999: %d%n", faixas[7]);
    System.out.printf("$1000 ou mais: %d%n", faixas[8]);

    System.out.println("\n Programa encerrado. Obrigado!");
        entrada.close();
    }
}
