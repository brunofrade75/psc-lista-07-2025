import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        List<Double> notas = new ArrayList<>();

        System.out.println("Digite as notas (digite -1 para encerrar):");

        while (true) {
            double valor = entrada.nextDouble();
            if (valor == -1) {
                break; 
            }
            notas.add(valor);
        }

        if (notas.isEmpty()) {
            System.out.println("Nenhuma nota foi informada.");
            System.out.println("Programa encerrado.");
            entrada.close();
            return;
        }

        int quantidade = notas.size();

        System.out.println("\nQuantidade de valores lidos: " + quantidade);
        System.out.print("Valores informados: ");
        for (double nota : notas) {
            System.out.print(nota + " ");
        }

        System.out.println("\n\nValores na ordem inversa:");
        for (int i = notas.size() - 1; i >= 0; i--) {
            System.out.println(notas.get(i));
        }

        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        double media = soma / quantidade;

        System.out.printf("%nSoma dos valores: %.2f%n", soma);
        System.out.printf("Média dos valores: %.2f%n", media);

        int acimaMedia = 0;
        for (double nota : notas) {
            if (nota > media) {
                acimaMedia++;
            }
        }

        int abaixoSete = 0;
        for (double nota : notas) {
            if (nota < 7) {
                abaixoSete++;
            }
        }

        System.out.println("Quantidade de valores acima da média: " + acimaMedia);
        System.out.println("Quantidade de valores abaixo de 7: " + abaixoSete);

        System.out.println("\n Programa encerrado. Obrigado!");
        entrada.close();
    }
}
