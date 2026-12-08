import java.util.Scanner;

public class Questao {

    String pergunta = "";
    String opcaoA = "";
    String opcaoB = "";
    String opcaoC = "";
    String opcaoD = "";
    String opcaoE = "";
    String correta = "";

    public boolean isCorreta(String resposta) {

        if (resposta.equalsIgnoreCase(this.correta)) {
            System.out.println("Parabens! Resposta correta!");
            System.out.println("Letra: " + this.correta);
            System.out.println();
            return true;

        } else {
            System.out.println("Resposta errada!");
            System.out.println("A resposta correta era: " + this.correta);
            System.out.println();
            return false;
        }
    }

    public String leiaResposta() {

        Scanner ler = new Scanner(System.in);
        String resp;

        do {
            System.out.print("Digite sua resposta: ");
            resp = ler.next();

        } while (!respostaValida(resp));

        return resp;
    }

    private boolean respostaValida(String resp) {

        if (resp.equalsIgnoreCase("A") ||
                resp.equalsIgnoreCase("B") ||
                resp.equalsIgnoreCase("C") ||
                resp.equalsIgnoreCase("D") ||
                resp.equalsIgnoreCase("E")) {

            return true;
        }

        System.out.println("Resposta invalida!");
        System.out.println("Digite A, B, C, D ou E.");

        return false;
    }

    public void escrevaQuestao() {

        System.out.println(pergunta);
        System.out.println();

        System.out.println(opcaoA);
        System.out.println(opcaoB);
        System.out.println(opcaoC);
        System.out.println(opcaoD);
        System.out.println(opcaoE);

        System.out.println();
    }
}
