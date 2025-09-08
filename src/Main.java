public class Main {

    public static void main(String[] args) {

        System.out.println("=== Cadastro Inicial dos Alunos ===");

        Aluno aluno1 = new Aluno("João da Silva", 12345, 8.0, 7.5);
        Aluno aluno2 = new Aluno("Maria Oliveira", 67890, 5.0, 6.0);

        aluno1.mostrarDados();
        aluno2.mostrarDados();

        System.out.println("\n=== Atualizando nota do Aluno 2 ===");

        aluno2.notaAv2 = 9.0;

        System.out.println("Dados do Aluno 2 após a atualização:");
        aluno2.mostrarDados();

        System.out.println("\n=== Verificando Situação dos Alunos ===");

        aluno1.verificarAprovacao();
        aluno2.verificarAprovacao();
    }
}
