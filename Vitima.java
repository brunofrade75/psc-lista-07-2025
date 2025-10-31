import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        List<String> perguntas = Arrays.asList(
            "Telefonou para a vítima?",
            "Esteve no local do crime?",
            "Mora perto da vítima?",
            "Devia para a vítima?",
            "Já trabalhou com a vítima?"
        );

        int respostasPositivas = 0;

        System.out.println("Responda com 'sim' ou 'não'.\n");

        for (String pergunta : perguntas) {
            System.out.print(pergunta + " ");
            String resposta = entrada.next().trim().toLowerCase();

            if (resposta.equals("sim") || resposta.equals("s")) {
                respostasPositivas++;
            }
        }

        String classificacao;
        if (respostasPositivas == 2) {
            classificacao = "Suspeita";
        } else if (respostasPositivas >= 3 && respostasPositivas <= 4) {
            classificacao = "Cúmplice";
        } else if (respostasPositivas == 5) {
            classificacao = "Assassino";
        } else {
            classificacao = "Inocente";
        }

        System.out.println("\n Classificação: " + classificacao);

        entrada.close();
    }
}
