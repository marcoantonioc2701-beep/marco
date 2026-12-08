import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Criando o cabecalho
        Cabecalho cabecalho = new Cabecalho();

        cabecalho.faculdade = "NOME DA SUA FACULDADE";
        cabecalho.aluno = "SEU NOME COMPLETO";
        cabecalho.professor = "NOME DO PROFESSOR";
        cabecalho.tema = "Informatica e Tecnologia";

        cabecalho.exibirCabecalho();

        // Criando a lista de questoes
        List<Questao> questoes = new ArrayList<>();

        // QUESTAO 1
        Questao q1 = new Questao();
        q1.pergunta = "1) O que significa a sigla CPU?";
        q1.opcaoA = "A) Central de Processamento Universal";
        q1.opcaoB = "B) Unidade Central de Processamento";
        q1.opcaoC = "C) Computador Pessoal Unico";
        q1.opcaoD = "D) Controle de Programa Unificado";
        q1.opcaoE = "E) Central de Programas Utilitarios";
        q1.correta = "B";
        questoes.add(q1);

        // QUESTAO 2
        Questao q2 = new Questao();
        q2.pergunta = "2) Qual linguagem e muito utilizada no desenvolvimento Android?";
        q2.opcaoA = "A) HTML";
        q2.opcaoB = "B) CSS";
        q2.opcaoC = "C) Kotlin";
        q2.opcaoD = "D) SQL";
        q2.opcaoE = "E) PHP";
        q2.correta = "C";
        questoes.add(q2);

        // QUESTAO 3
        Questao q3 = new Questao();
        q3.pergunta = "3) Qual componente armazena dados temporariamente?";
        q3.opcaoA = "A) HD";
        q3.opcaoB = "B) SSD";
        q3.opcaoC = "C) Pendrive";
        q3.opcaoD = "D) Memoria RAM";
        q3.opcaoE = "E) DVD";
        q3.correta = "D";
        questoes.add(q3);

        // QUESTAO 4
        Questao q4 = new Questao();
        q4.pergunta = "4) Qual empresa desenvolveu a linguagem Java originalmente?";
        q4.opcaoA = "A) Microsoft";
        q4.opcaoB = "B) Apple";
        q4.opcaoC = "C) Google";
        q4.opcaoD = "D) IBM";
        q4.opcaoE = "E) Sun Microsystems";
        q4.correta = "E";
        questoes.add(q4);

        // QUESTAO 5
        Questao q5 = new Questao();
        q5.pergunta = "5) Qual destes e um sistema operacional?";
        q5.opcaoA = "A) Windows";
        q5.opcaoB = "B) Google";
        q5.opcaoC = "C) Java";
        q5.opcaoD = "D) Instagram";
        q5.opcaoE = "E) HTML";
        q5.correta = "A";
        questoes.add(q5);

        // QUESTAO 6
        Questao q6 = new Questao();
        q6.pergunta = "6) O que significa a sigla HTML?";
        q6.opcaoA = "A) High Technology Machine Language";
        q6.opcaoB = "B) Home Tool Markup Language";
        q6.opcaoC = "C) HyperText Markup Language";
        q6.opcaoD = "D) Hyper Transfer Main Language";
        q6.opcaoE = "E) Hardware Text Machine Language";
        q6.correta = "C";
        questoes.add(q6);

        // QUESTAO 7
        Questao q7 = new Questao();
        q7.pergunta = "7) Qual simbolo representa a multiplicacao em Java?";
        q7.opcaoA = "A) +";
        q7.opcaoB = "B) *";
        q7.opcaoC = "C) /";
        q7.opcaoD = "D) -";
        q7.opcaoE = "E) %";
        q7.correta = "B";
        questoes.add(q7);

        // QUESTAO 8
        Questao q8 = new Questao();
        q8.pergunta = "8) Qual comando imprime uma mensagem no console em Java?";
        q8.opcaoA = "A) Console.write()";
        q8.opcaoB = "B) print.console()";
        q8.opcaoC = "C) System.input()";
        q8.opcaoD = "D) System.out.println()";
        q8.opcaoE = "E) Java.print()";
        q8.correta = "D";
        questoes.add(q8);

        // QUESTAO 9
        Questao q9 = new Questao();
        q9.pergunta = "9) Qual extensao identifica um arquivo Java?";
        q9.opcaoA = "A) .html";
        q9.opcaoB = "B) .exe";
        q9.opcaoC = "C) .java";
        q9.opcaoD = "D) .txt";
        q9.opcaoE = "E) .css";
        q9.correta = "C";
        questoes.add(q9);

        // QUESTAO 10
        Questao q10 = new Questao();
        q10.pergunta = "10) Qual estrutura e utilizada para repeticao em Java?";
        q10.opcaoA = "A) if";
        q10.opcaoB = "B) switch";
        q10.opcaoC = "C) class";
        q10.opcaoD = "D) return";
        q10.opcaoE = "E) for";
        q10.correta = "E";
        questoes.add(q10);

        // QUESTAO 11
        Questao q11 = new Questao();
        q11.pergunta = "11) Qual dispositivo e utilizado para entrada de dados?";
        q11.opcaoA = "A) Teclado";
        q11.opcaoB = "B) Monitor";
        q11.opcaoC = "C) Impressora";
        q11.opcaoD = "D) Caixa de som";
        q11.opcaoE = "E) Projetor";
        q11.correta = "A";
        questoes.add(q11);

        // QUESTAO 12
        Questao q12 = new Questao();
        q12.pergunta = "12) Qual metodo e o ponto de entrada de um programa Java?";
        q12.opcaoA = "A) start()";
        q12.opcaoB = "B) main()";
        q12.opcaoC = "C) run()";
        q12.opcaoD = "D) begin()";
        q12.opcaoE = "E) execute()";
        q12.correta = "B";
        questoes.add(q12);

        // QUESTAO 13
        Questao q13 = new Questao();
        q13.pergunta = "13) Qual destas opcoes e uma estrutura condicional?";
        q13.opcaoA = "A) for";
        q13.opcaoB = "B) while";
        q13.opcaoC = "C) if";
        q13.opcaoD = "D) import";
        q13.opcaoE = "E) package";
        q13.correta = "C";
        questoes.add(q13);

        // QUESTAO 14
        Questao q14 = new Questao();
        q14.pergunta = "14) Qual destes e um navegador de internet?";
        q14.opcaoA = "A) Linux";
        q14.opcaoB = "B) Java";
        q14.opcaoC = "C) Windows";
        q14.opcaoD = "D) Google Chrome";
        q14.opcaoE = "E) Python";
        q14.correta = "D";
        questoes.add(q14);

        // QUESTAO 15
        Questao q15 = new Questao();
        q15.pergunta = "15) Qual estrutura de dados permite armazenar varios elementos em Java?";
        q15.opcaoA = "A) Scanner";
        q15.opcaoB = "B) System";
        q15.opcaoC = "C) String";
        q15.opcaoD = "D) Math";
        q15.opcaoE = "E) ArrayList";
        q15.correta = "E";
        questoes.add(q15);

        // INICIO DO QUIZ
        int acertos = 0;

        System.out.println("==========================================");
        System.out.println("             INICIANDO QUIZ               ");
        System.out.println("==========================================");

        // Percorrendo todas as questoes
        for (Questao questao : questoes) {

            questao.escrevaQuestao();

            String resposta = questao.leiaResposta();

            if (questao.isCorreta(resposta)) {
                acertos++;
            }

            System.out.println("------------------------------------------");
        }

        // CALCULO DOS RESULTADOS
        int totalQuestoes = questoes.size();

        double media = (acertos * 100.0) / totalQuestoes;

        // RESULTADO FINAL
        System.out.println();
        System.out.println("==========================================");
        System.out.println("             RESULTADO FINAL              ");
        System.out.println("==========================================");

        System.out.println("Total de questoes: " + totalQuestoes);
        System.out.println("Quantidade de acertos: " + acertos);

        System.out.printf("Media de acertos: %.2f%%%n", media);

        System.out.println();
        System.out.println("Obrigado por participar do nosso QUIZ!");
        System.out.println("Esperamos que tenha gostado!");
        System.out.println("==========================================");

    }
}

