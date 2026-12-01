
public class Questao {

    String pergunta;
    String opcaoA;
    String opcaoB;
    String opcaoC;
    String opcaoD;
    String opcaoE;
    String correta;

    public Questao(String pergunta, String opcaoA,
                   String opcaoB, String opcaoC,
                   String opcaoD, String opcaoE,
                   String correta) {

        this.pergunta = pergunta;
        this.opcaoA = opcaoA;
        this.opcaoB = opcaoB;
        this.opcaoC = opcaoC;
        this.opcaoD = opcaoD;
        this.opcaoE = opcaoE;
        this.correta = correta;
    }
}

