import java.util.ArrayList;
import java.util.Scanner;

public class Atividade2 {

    ArrayList<String> responses = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    public void Questions() {

        System.out.println("Você deve responder as seguintes perguntas com 'sim' ou 'não':");

        responses.add(validarResposta("Telefonou para a vítima? "));
        responses.add(validarResposta("Esteve no local do crime? "));
        responses.add(validarResposta("Mora perto da vítima? "));
        responses.add(validarResposta("Devia para a vítima? "));
        responses.add(validarResposta("Já trabalhou com a vítima? "));
    }

    public String validarResposta(String pergunta) {

        String resposta;

        do {
            System.out.print(pergunta);
            resposta = scanner.nextLine();

            if (!resposta.equalsIgnoreCase("sim") &&
                !resposta.equalsIgnoreCase("não") && 
                !resposta.equalsIgnoreCase("nao") &&
                !resposta.trim().isEmpty()
            ) {

                System.out.println("Resposta inválida! Digite apenas 'sim' ou 'não'.");
            }

        } while (!resposta.equalsIgnoreCase("sim") &&
                 !resposta.equalsIgnoreCase("não") &&
                 !resposta.equalsIgnoreCase("nao"));

        return resposta;
    }

    public String classify() {
        long positiveResponses = responses.stream()
            .filter(response -> response.equalsIgnoreCase("sim"))
            .count();

        if (positiveResponses == 5) {
            return "Assassino";
        } else if (positiveResponses >= 3) {
            return "Cúmplice";
        } else if (positiveResponses == 2) {
            return "Suspeito";
        } else {
            return "Inocente";
        }
    }
}