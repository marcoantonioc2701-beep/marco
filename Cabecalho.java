public class Cabecalho {

    String faculdade;
    String aluno;
    String professor;
    String tema;

    public void exibirCabecalho() {

        System.out.println("==========================================");
        System.out.println("             SISTEMA DE QUIZ              ");
        System.out.println("==========================================");

        System.out.println("Faculdade: " + faculdade);
        System.out.println("Aluno: " + aluno);
        System.out.println("Professor: " + professor);
        System.out.println("Tema: " + tema);

        System.out.println("==========================================");
        System.out.println();
        System.out.println("Bem-vindo ao nosso QUIZ!");
        System.out.println("Responda as 15 perguntas.");
        System.out.println();

    }
}

