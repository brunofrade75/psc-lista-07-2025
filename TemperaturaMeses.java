import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        String[] meses = {
            "Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho",
            "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"
        };

        double[] temperaturas = new double[12];
        double soma = 0;

        System.out.println("Digite a temperatura média de cada mês do ano:");

        // Entrada das temperaturas
        for (int i = 0; i < 12; i++) {
            System.out.print(meses[i] + ": ");
            temperaturas[i] = entrada.nextDouble();
            soma += temperaturas[i];
        }

        // Cálculo da média anual
        double mediaAnual = soma / 12;

        System.out.printf("%n Média anual das temperaturas: %.2f°C%n%n", mediaAnual);

        // Exibir os meses acima da média
        System.out.println("️ Meses com temperatura acima da média anual:");
        for (int i = 0; i < 12; i++) {
            if (temperaturas[i] > mediaAnual) {
                System.out.printf("%02d - %s: %.2f°C%n", (i + 1), meses[i], temperaturas[i]);
            }
        }

        entrada.close();
    }
}
