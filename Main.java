
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        List<Questao> questoes = new ArrayList<>();

        Cabecalho.mostrar();

        // Questao de exemplo
        questoes.add(new Questao(
                "1) O que significa a sigla CPU?",
                "A) Central de Processamento Universal",
                "B) Unidade Central de Processamento",
                "C) Controle de Processamento Unico",
                "D) Unidade de Computador Principal",
                "E) Central de Programa Unico",
                "B"
        ));

        int acertos = 0;

        for (Questao q : questoes) {

            System.out.println("\n" + q.pergunta);
            System.out.println(q.opcaoA);
            System.out.println(q.opcaoB);
            System.out.println(q.opcaoC);
            System.out.println(q.opcaoD);
            System.out.println(q.opcaoE);

            System.out.print("Digite sua resposta: ");

            String resposta = entrada.nextLine()
                    .trim().toUpperCase();

            if (resposta.equals(q.correta)) {
                System.out.println("Resposta correta!");
                acertos++;
            } else {
                System.out.println("Resposta incorreta!");
            }
        }

        double media = (acertos * 10.0) / questoes.size();

        System.out.println("\n================================");
        System.out.println("          RESULTADO");
        System.out.println("================================");

        System.out.println("Acertos: " + acertos);
        System.out.println("Total de perguntas: " + questoes.size());

        System.out.printf(
                Locale.forLanguageTag("pt-BR"),
                "Media final: %.2f%n", media
        );

        System.out.println("Obrigado por participar!");

        entrada.close();
    }
}
